package com.alpha.app

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test

class CalculatorTest {
    private val calculator = Calculator()

    @Test
    fun `add returns the sum`() {
        assertEquals(5, calculator.add(2, 3))
    }

    @Test
    fun `subtract returns the difference`() {
        assertEquals(-1, calculator.subtract(2, 3))
    }

    @Test
    fun `multiply returns the product`() {
        assertEquals(6, calculator.multiply(2, 3))
    }

    @Test
    fun `divide returns the quotient`() {
        assertEquals(3, calculator.divide(6, 2))
    }

    @Test
    fun `divide by zero throws ArithmeticException`() {
        assertThrows(ArithmeticException::class.java) { calculator.divide(1, 0) }
    }
}
