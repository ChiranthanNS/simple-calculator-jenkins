package com.Calculator_Jenkins;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @Test
    void addsNumbers() {
        assertEquals(8, calculator.add(5, 3));
    }

    @Test
    void subtractsNumbers() {
        assertEquals(2, calculator.subtract(5, 3));
    }

    @Test
    void multipliesNumbers() {
        assertEquals(15, calculator.multiply(5, 3));
    }

    @Test
    void dividesNumbers() {
        assertEquals(2.0, calculator.divide(6, 3));
    }

    @Test
    void rejectsDivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(5, 0));
    }

    @Test
    void checksPositiveNumbers() {
        assertTrue(calculator.isPositive(5));
        assertFalse(calculator.isPositive(0));
        assertFalse(calculator.isPositive(-5));
    }
}
