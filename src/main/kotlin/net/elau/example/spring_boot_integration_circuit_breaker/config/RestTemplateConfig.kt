package net.elau.example.spring_boot_integration_circuit_breaker.config

import net.elau.example.spring_boot_integration_circuit_breaker.integration.decoder.CustomResponseErrorHandler
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.client.RestTemplate

@Configuration
class RestTemplateConfig(private val customResponseErrorHandler: CustomResponseErrorHandler) {

    @Bean
    fun restTemplate(): RestTemplate {
        val restTemplate = RestTemplate()
        restTemplate.errorHandler = customResponseErrorHandler
        return restTemplate
    }
}