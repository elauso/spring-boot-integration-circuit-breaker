package net.elau.example.spring_boot_integration_circuit_breaker.integration.health

import io.github.resilience4j.circuitbreaker.CircuitBreaker
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry
import org.springframework.boot.actuate.health.Health
import org.springframework.boot.actuate.health.HealthIndicator
import org.springframework.stereotype.Component

@Component("userServiceCB")
class UserServiceCircuitBreakerHealthIndicator(
    private val registry: CircuitBreakerRegistry
) : HealthIndicator {

    override fun health(): Health {
        val cb: CircuitBreaker = registry.circuitBreaker("user")
        return when (cb.state) {
            CircuitBreaker.State.OPEN -> Health.down().withDetail("state", cb.state.name).build()
            CircuitBreaker.State.HALF_OPEN -> Health.unknown().withDetail("state", cb.state.name).build()
            CircuitBreaker.State.CLOSED -> Health.up().withDetail("state", cb.state.name).build()
            else -> Health.up().withDetail("state", cb.state.name).build()
        }
    }
}