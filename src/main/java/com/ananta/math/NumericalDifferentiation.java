package com.ananta.math;

import java.util.function.DoubleUnaryOperator;

/** Finite-difference differentiation utilities. */
public final class NumericalDifferentiation {
    private NumericalDifferentiation() { }
    public static double centralDifference(DoubleUnaryOperator f, double x, double h) {
        if (f == null || !Double.isFinite(x) || !Double.isFinite(h) || h <= 0)
            throw new IllegalArgumentException("Function, finite x and positive h are required.");
        return (f.applyAsDouble(x+h) - f.applyAsDouble(x-h)) / (2*h);
    }
    public static double secondCentralDifference(DoubleUnaryOperator f, double x, double h) {
        if (f == null || !Double.isFinite(x) || !Double.isFinite(h) || h <= 0)
            throw new IllegalArgumentException("Function, finite x and positive h are required.");
        return (f.applyAsDouble(x+h) - 2*f.applyAsDouble(x) + f.applyAsDouble(x-h)) / (h*h);
    }
}
