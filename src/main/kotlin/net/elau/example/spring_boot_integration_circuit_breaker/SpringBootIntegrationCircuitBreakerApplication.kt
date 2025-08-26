package net.elau.example.spring_boot_integration_circuit_breaker

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class SpringBootIntegrationCircuitBreakerApplication

fun main(args: Array<String>) {
	runApplication<SpringBootIntegrationCircuitBreakerApplication>(*args)
}
