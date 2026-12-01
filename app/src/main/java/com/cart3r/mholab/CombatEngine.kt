package com.cart3r.mholab

data class CombatResult(
    val baseDamage: Double,
    val multiplier: Double,
    val finalDamage: Double
)

object CombatEngine {

    fun calculate(
        baseDamage: Double,
        multiplier: Double
    ): CombatResult {

        require(baseDamage >= 0) {
            "Base damage tidak boleh negatif"
        }

        require(multiplier >= 0) {
            "Multiplier tidak boleh negatif"
        }

        return CombatResult(
            baseDamage = baseDamage,
            multiplier = multiplier,
            finalDamage = baseDamage * multiplier
        )
    }
}

object StaminaSimulator {

    fun regenerate(
        current: Double,
        maximum: Double,
        amount: Double
    ): Double {

        require(maximum >= 0)
        require(amount >= 0)

        return (current + amount).coerceIn(0.0, maximum)
    }

    fun consume(
        current: Double,
        amount: Double
    ): Double {

        require(current >= 0)
        require(amount >= 0)

        return (current - amount).coerceAtLeast(0.0)
    }
}
