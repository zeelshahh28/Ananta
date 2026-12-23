package com.ananta;

import com.ananta.math.NumericalIntegration;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NumericalIntegrationTest {

    private static final double TOLERANCE = 1e-9;

    @Test
    void testTrapezoidalConstantFunction() {
        double result = NumericalIntegration.trapezoidal(x -> 5.0, 0, 4, 10);
        assertEquals(20.0, result, TOLERANCE);
    }

    @Test
    void testTrapezoidalLinearFunction() {
        double result = NumericalIntegration.trapezoidal(x -> 2 * x + 1, 0, 3, 100);
        assertEquals(12.0, result, TOLERANCE);
    }

    @Test
    void testTrapezoidalQuadraticFunction() {
        double result = NumericalIntegration.trapezoidal(x -> x * x, 0, 2, 10000);
        assertEquals(8.0 / 3.0, result, 1e-6);
    }

    @Test
    void testTrapezoidalReversedBounds() {
        double result = NumericalIntegration.trapezoidal(x -> x, 2, 0, 100);
        assertEquals(-2.0, result, TOLERANCE);
    }

    @Test
    void testSimpsonsConstantFunction() {
        double result = NumericalIntegration.simpsons(x -> 5.0, 0, 4, 10);
        assertEquals(20.0, result, TOLERANCE);
    }

    @Test
    void testSimpsonsLinearFunction() {
        double result = NumericalIntegration.simpsons(x -> 2 * x + 1, 0, 3, 10);
        assertEquals(12.0, result, TOLERANCE);
    }

    @Test
    void testSimpsonsQuadraticFunction() {
        double result = NumericalIntegration.simpsons(x -> x * x, 0, 2, 10);
        assertEquals(8.0 / 3.0, result, TOLERANCE);
    }

    @Test
    void testSimpsonsCubicFunction() {
        double result = NumericalIntegration.simpsons(x -> x * x * x, 0, 2, 10);
        assertEquals(4.0, result, TOLERANCE);
    }

    @Test
    void testSimpsonsSineFunction() {
        double result = NumericalIntegration.simpsons(Math::sin, 0, Math.PI, 100);
        assertEquals(2.0, result, 1e-7);
    }

    @Test
    void testSimpsonsReversedBounds() {
        double result = NumericalIntegration.simpsons(x -> x, 2, 0, 10);
        assertEquals(-2.0, result, TOLERANCE);
    }

    @Test
    void testNullFunctionRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> NumericalIntegration.trapezoidal(null, 0, 1, 10));
    }

    @Test
    void testZeroIntervalsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> NumericalIntegration.trapezoidal(x -> x, 0, 1, 0));
    }

    @Test
    void testNegativeIntervalsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> NumericalIntegration.trapezoidal(x -> x, 0, 1, -5));
    }

    @Test
    void testOddIntervalsRejectedBySimpsons() {
        assertThrows(IllegalArgumentException.class,
                () -> NumericalIntegration.simpsons(x -> x, 0, 1, 5));
    }

    @Test
    void testNonFiniteBoundsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> NumericalIntegration.trapezoidal(x -> x, Double.NaN, 1, 10));
    }
}
