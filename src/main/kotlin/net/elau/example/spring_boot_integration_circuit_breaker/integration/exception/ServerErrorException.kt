package net.elau.example.spring_boot_integration_circuit_breaker.integration.exception

class ServerErrorException(message: String) : RuntimeException(message) {
}