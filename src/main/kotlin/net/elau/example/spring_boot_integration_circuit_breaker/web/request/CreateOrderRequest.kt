package net.elau.example.spring_boot_integration_circuit_breaker.web.request

import java.util.*

data class CreateOrderRequest(
    val userId: Long,
    val productCode: UUID
)
