package net.elau.example.spring_boot_integration_circuit_breaker.service

import net.elau.example.spring_boot_integration_circuit_breaker.dto.UserDTO
import net.elau.example.spring_boot_integration_circuit_breaker.exception.UserNotFoundException
import net.elau.example.spring_boot_integration_circuit_breaker.integration.client.UserClient
import net.elau.example.spring_boot_integration_circuit_breaker.integration.exception.ServiceUnavailableException
import net.elau.example.spring_boot_integration_circuit_breaker.mapper.toDTO
import org.slf4j.LoggerFactory
import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory
import org.springframework.stereotype.Service

@Service
class UserService(
    private val circuitBreakerFactory: CircuitBreakerFactory<*, *>,
    private val userClient: UserClient
) {
    private val logger = LoggerFactory.getLogger(UserService::class.java)

    fun findUserById(userId: Long): UserDTO =
        circuitBreakerFactory.create("userServiceCB").run(
            { userClient.findById(userId)?.toDTO() ?: throw UserNotFoundException(userId) },
            { ex -> fallbackForFindUserById(userId, ex) })

    fun fallbackForFindUserById(userId: Long, ex: Throwable): UserDTO {
        logger.debug("m=fallbackForFindUserById, msg=Circuit-breaker is opened")
        throw ServiceUnavailableException("The user client integration is not available")
    }
}