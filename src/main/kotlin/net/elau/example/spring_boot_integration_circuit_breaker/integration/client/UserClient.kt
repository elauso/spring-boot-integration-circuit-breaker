package net.elau.example.spring_boot_integration_circuit_breaker.integration.client

import net.elau.example.spring_boot_integration_circuit_breaker.integration.response.UserResponseIntegration
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Component
import org.springframework.web.client.RestTemplate

@Component
class UserClient(
    private val restTemplate: RestTemplate,
    @param:Value("\${integration.user.base-url}") private val baseUrl: String
) {

    fun findById(id: Long) =
        restTemplate.getForObject("$baseUrl/users/$id", UserResponseIntegration::class.java)
}