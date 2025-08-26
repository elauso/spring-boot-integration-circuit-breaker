package net.elau.example.spring_boot_integration_circuit_breaker.mapper

import net.elau.example.spring_boot_integration_circuit_breaker.dto.CreateOrderDTO
import net.elau.example.spring_boot_integration_circuit_breaker.dto.OrderDTO
import net.elau.example.spring_boot_integration_circuit_breaker.web.request.CreateOrderRequest
import net.elau.example.spring_boot_integration_circuit_breaker.web.response.OrderResponse

fun CreateOrderRequest.toDTO() = CreateOrderDTO(
    userId = userId,
    productCode = productCode
)

fun OrderDTO.toResponse() = OrderResponse(
    code = code
)