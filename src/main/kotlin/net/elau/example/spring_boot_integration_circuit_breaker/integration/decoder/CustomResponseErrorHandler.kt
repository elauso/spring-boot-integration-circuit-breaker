package net.elau.example.spring_boot_integration_circuit_breaker.integration.decoder

import net.elau.example.spring_boot_integration_circuit_breaker.integration.exception.ClientErrorException
import net.elau.example.spring_boot_integration_circuit_breaker.integration.exception.IntegrationException
import net.elau.example.spring_boot_integration_circuit_breaker.integration.exception.ServerErrorException
import org.springframework.http.client.ClientHttpResponse
import org.springframework.stereotype.Component
import org.springframework.web.client.ResponseErrorHandler
import java.io.BufferedReader
import java.io.InputStreamReader
import java.nio.charset.StandardCharsets

@Component
class CustomResponseErrorHandler : ResponseErrorHandler {

    override fun hasError(response: ClientHttpResponse): Boolean {
        return response.statusCode.isError
    }

    override fun handleError(response: ClientHttpResponse) {
        val statusCode = response.statusCode
        if (statusCode.value() == 404) {
            return
        }

        val body = BufferedReader(InputStreamReader(response.body, StandardCharsets.UTF_8))
            .lines()
            .reduce { acc, line -> "$acc$line" }
            .orElse("")

        when {
            statusCode.is4xxClientError -> throw ClientErrorException("Client error - body=$body")
            statusCode.is5xxServerError -> throw ServerErrorException("Server error - body=$body")
            else -> throw IntegrationException("Integration error [${response.statusCode}] - body=$body")
        }
    }
}
