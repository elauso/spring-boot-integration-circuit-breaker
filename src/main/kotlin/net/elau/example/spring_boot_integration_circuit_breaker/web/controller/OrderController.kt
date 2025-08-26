package net.elau.example.spring_boot_integration_circuit_breaker.web.controller

import net.elau.example.spring_boot_integration_circuit_breaker.mapper.toDTO
import net.elau.example.spring_boot_integration_circuit_breaker.mapper.toResponse
import net.elau.example.spring_boot_integration_circuit_breaker.service.OrderService
import net.elau.example.spring_boot_integration_circuit_breaker.web.request.CreateOrderRequest
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/orders")
class OrderController(private val orderService: OrderService) {
    private val logger = LoggerFactory.getLogger(OrderController::class.java)

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@RequestBody createOrderRequest: CreateOrderRequest) =
        orderService.create(createOrderRequest.toDTO())
            .also { logger.info("Order with code={} created with success", it.code) }
            .toResponse()
}