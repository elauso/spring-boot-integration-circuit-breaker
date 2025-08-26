package net.elau.example.spring_boot_integration_circuit_breaker.service

import net.elau.example.spring_boot_integration_circuit_breaker.dto.CreateOrderDTO
import net.elau.example.spring_boot_integration_circuit_breaker.dto.OrderDTO
import net.elau.example.spring_boot_integration_circuit_breaker.exception.UserNotFoundException
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import java.util.*

@Service
class OrderService(private val userService: UserService) {
    private val logger = LoggerFactory.getLogger(OrderService::class.java)

    fun create(createOrderDTO: CreateOrderDTO): OrderDTO {
        runCatching {
            userService.findUserById(createOrderDTO.userId)
        }.onSuccess {
            logger.debug("Retrieved user={} for create order of product-code={}", it.name, createOrderDTO.productCode)
        }.onFailure { ex ->
            if (ex is UserNotFoundException) {
                throw ex
            }
            logger.debug("Failed to retrieve user - error=${ex.message}, calling async register order...")
        }

        val createdOrderCode = UUID.randomUUID()

        logger.debug(
            "Created order={} for product-code={}",
            createdOrderCode,
            createOrderDTO.productCode,
        )

        return OrderDTO(createdOrderCode)
    }
}
