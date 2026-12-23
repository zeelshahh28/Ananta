package com.ananta.math;

import java.util.function.DoubleUnaryOperator;

/**
 * Numerical integration methods for definite integrals.
 */
public final class NumericalIntegration {

    private NumericalIntegration() {
    }

    /**
     * Calculates an integral using the Trapezoidal Rule.
     */
    public static double trapezoidal(
            DoubleUnaryOperator function,
            double lower,
            double upper,
            int intervals) {

        validate(function, lower, upper, intervals);

        double h = (upper - lower) / intervals;

        double sum = 0.5 * function.applyAsDouble(lower)
                + 0.5 * function.applyAsDouble(upper);

        for (int i = 1; i < intervals; i++) {
            double x = lower + i * h;
            sum += function.applyAsDouble(x);
        }

        return sum * h;
    }

    /**
     * Calculates an integral using Simpson's 1/3 Rule.
     * The number of intervals must be positive and even.
     */
    public static double simpsons(
            DoubleUnaryOperator function,
            double lower,
            double upper,
            int intervals) {

        validate(function, lower, upper, intervals);

        if (intervals % 2 != 0) {
            throw new IllegalArgumentException(
                    "Simpson's rule requires an even number of intervals.");
        }

        double h = (upper - lower) / intervals;

        double sum = function.applyAsDouble(lower)
                + function.applyAsDouble(upper);

        for (int i = 1; i < intervals; i++) {
            double x = lower + i * h;

            if (i % 2 == 0) {
                sum += 2.0 * function.applyAsDouble(x);
            } else {
                sum += 4.0 * function.applyAsDouble(x);
            }
        }

        return sum * h / 3.0;
    }

    private static void validate(
            DoubleUnaryOperator function,
            double lower,
            double upper,
            int intervals) {

        if (function == null) {
            throw new IllegalArgumentException("Function cannot be null.");
        }

        if (!Double.isFinite(lower) || !Double.isFinite(upper)) {
            throw new IllegalArgumentException("Bounds must be finite.");
        }

        if (intervals <= 0) {
            throw new IllegalArgumentException(
                    "Number of intervals must be positive.");
        }
    }
}
