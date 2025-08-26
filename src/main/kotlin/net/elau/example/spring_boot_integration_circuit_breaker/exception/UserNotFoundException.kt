package net.elau.example.spring_boot_integration_circuit_breaker.exception

class UserNotFoundException(id: Long) : RuntimeException("User with id=$id not found")
