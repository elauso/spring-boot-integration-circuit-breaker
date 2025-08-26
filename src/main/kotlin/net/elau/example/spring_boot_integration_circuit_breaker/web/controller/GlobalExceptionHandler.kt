package net.elau.example.spring_boot_integration_circuit_breaker.web.controller

import net.elau.example.spring_boot_integration_circuit_breaker.exception.UserNotFoundException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler

@ControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException::class)
    fun handleUserNotFound(ex: UserNotFoundException): ResponseEntity<String> =
        ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(ex.message ?: "User not found")

    @ExceptionHandler(Exception::class)
    fun handleGenericException(ex: Exception): ResponseEntity<String> =
        ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Ocurred an internal server error: ${ex.message}")
}