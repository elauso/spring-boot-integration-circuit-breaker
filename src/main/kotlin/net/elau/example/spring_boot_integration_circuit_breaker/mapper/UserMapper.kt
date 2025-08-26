package net.elau.example.spring_boot_integration_circuit_breaker.mapper

import net.elau.example.spring_boot_integration_circuit_breaker.dto.UserDTO
import net.elau.example.spring_boot_integration_circuit_breaker.integration.response.UserResponseIntegration

fun UserResponseIntegration.toDTO() = UserDTO(
    id = id,
    name = name,
    role = role
)