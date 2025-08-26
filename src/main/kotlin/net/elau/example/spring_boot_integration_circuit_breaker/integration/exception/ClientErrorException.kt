package net.elau.example.spring_boot_integration_circuit_breaker.integration.exception

class ClientErrorException(message: String) : RuntimeException(message) {
}