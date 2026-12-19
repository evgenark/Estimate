package io.github.evgenark.estimate.core.common

import java.math.BigDecimal
import java.math.MathContext
import java.math.RoundingMode

object DecimalUtils {

    const val MAX_DECIMAL_SCALE = 3
    const val MAX_MONEY_SCALE = 2
    const val MAX_MONEY_INTEGER_DIGITS = 12

    val MATH_CONTEXT = MathContext(34, RoundingMode.HALF_EVEN)

    /**
     * Проверяет положительное число
     * с допустимым количеством знаков после запятой.
     */
    fun isValidPositive(
        value: BigDecimal,
        maxScale: Int = MAX_DECIMAL_SCALE
    ): Boolean {
        if (value.signum() <= 0 || maxScale < 0) {
            return false
        }

        val normalized = value.stripTrailingZeros()

        return normalized.scale().coerceAtLeast(0) <= maxScale
    }

    /**
     * Проверяет денежное значение:
     * положительное число, не более 12 цифр до запятой
     * и не более 2 цифр после запятой.
     */
    fun isValidMoney(value: BigDecimal): Boolean {
        if (!isValidPositive(value, MAX_MONEY_SCALE)) {
            return false
        }

        val normalized = value.stripTrailingZeros()
        val integerDigits =
            (normalized.precision() - normalized.scale()).coerceAtLeast(0)

        return integerDigits <= MAX_MONEY_INTEGER_DIGITS
    }
}
