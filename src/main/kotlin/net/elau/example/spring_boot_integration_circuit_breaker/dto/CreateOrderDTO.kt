package net.elau.example.spring_boot_integration_circuit_breaker.dto

import java.util.UUID

data class CreateOrderDTO(
    val userId: Long,
    val productCode: UUID
)
