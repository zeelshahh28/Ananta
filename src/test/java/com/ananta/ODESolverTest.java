package com.ananta;

import com.ananta.math.ODESolver;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ODESolverTest {

    private static final double TOLERANCE = 1e-6;

    @Test
    void testEulerExponentialGrowth() {
        List<ODESolver.Point> result =
                ODESolver.euler((t, y) -> y, 0, 1, 0.01, 100);

        assertEquals(101, result.size());
        assertEquals(0.01, result.get(1).t(), TOLERANCE);
        assertEquals(1.0, result.get(0).y(), TOLERANCE);
        assertEquals(2.7048, result.get(100).y(), 1e-3);
    }

    @Test
    void testMidpointExponentialGrowth() {
        List<ODESolver.Point> result =
                ODESolver.midpoint((t, y) -> y, 0, 1, 0.001, 1000);

        assertEquals(Math.E, result.get(1000).y(), 1e-6);
    }

    @Test
    void testRungeKutta4ExponentialGrowth() {
        List<ODESolver.Point> result =
                ODESolver.rungeKutta4((t, y) -> y, 0, 1, 0.1, 10);

        assertEquals(Math.E, result.get(10).y(), 3e-6);
    }

    @Test
    void testEulerConstantDerivative() {
        List<ODESolver.Point> result =
                ODESolver.euler((t, y) -> 2.0, 0, 1, 0.1, 10);

        assertEquals(3.0, result.get(10).y(), TOLERANCE);
    }

    @Test
    void testMidpointConstantDerivative() {
        List<ODESolver.Point> result =
                ODESolver.midpoint((t, y) -> 2.0, 0, 1, 0.1, 10);

        assertEquals(3.0, result.get(10).y(), TOLERANCE);
    }

    @Test
    void testRungeKutta4ConstantDerivative() {
        List<ODESolver.Point> result =
                ODESolver.rungeKutta4((t, y) -> 2.0, 0, 1, 0.1, 10);

        assertEquals(3.0, result.get(10).y(), TOLERANCE);
    }

    @Test
    void testEulerLinearFunction() {
        List<ODESolver.Point> result =
                ODESolver.euler((t, y) -> t, 0, 0, 0.01, 100);

        assertEquals(0.495, result.get(100).y(), TOLERANCE);
    }

    @Test
    void testRungeKutta4LinearFunction() {
        List<ODESolver.Point> result =
                ODESolver.rungeKutta4((t, y) -> t, 0, 0, 0.1, 10);

        assertEquals(0.5, result.get(10).y(), TOLERANCE);
    }

    @Test
    void testInitialPointIsIncluded() {
        List<ODESolver.Point> result =
                ODESolver.rungeKutta4((t, y) -> y, 2, 5, 0.1, 10);

        assertEquals(2.0, result.get(0).t(), TOLERANCE);
        assertEquals(5.0, result.get(0).y(), TOLERANCE);
    }

    @Test
    void testZeroStepsReturnsInitialPoint() {
        List<ODESolver.Point> result =
                ODESolver.euler((t, y) -> y, 0, 1, 0.1, 0);

        assertEquals(1, result.size());
        assertEquals(1.0, result.get(0).y(), TOLERANCE);
    }

    @Test
    void testNegativeStepSize() {
        List<ODESolver.Point> result =
                ODESolver.rungeKutta4((t, y) -> y, 1, Math.E, -0.1, 10);

        assertEquals(0.0, result.get(10).t(), TOLERANCE);
        assertEquals(1.0, result.get(10).y(), TOLERANCE);
    }

    @Test
    void testResultsAreImmutable() {
        List<ODESolver.Point> result =
                ODESolver.euler((t, y) -> y, 0, 1, 0.1, 10);

        assertThrows(UnsupportedOperationException.class,
                () -> result.add(new ODESolver.Point(2, 3)));
    }

    @Test
    void testNullFunctionRejected() {
        assertThrows(NullPointerException.class,
                () -> ODESolver.euler(null, 0, 1, 0.1, 10));
    }

    @Test
    void testZeroStepSizeRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> ODESolver.euler((t, y) -> y, 0, 1, 0, 10));
    }

    @Test
    void testNegativeNumberOfStepsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> ODESolver.euler((t, y) -> y, 0, 1, 0.1, -1));
    }

    @Test
    void testNonFiniteInitialValueRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> ODESolver.euler((t, y) -> y, 0, Double.NaN, 0.1, 10));
    }

    @Test
    void testNonFiniteDerivativeRejected() {
        assertThrows(ArithmeticException.class,
                () -> ODESolver.euler((t, y) -> Double.POSITIVE_INFINITY,
                        0, 1, 0.1, 1));
    }
}
