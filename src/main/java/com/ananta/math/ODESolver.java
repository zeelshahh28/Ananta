package com.ananta.math;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.DoubleBinaryOperator;

/**
 * Numerical solvers for first-order ordinary differential equations:
 * dy/dt = f(t, y).
 */
public final class ODESolver {

    private ODESolver() {
    }

    public record Point(double t, double y) {
    }

    public static List<Point> euler(
            DoubleBinaryOperator function,
            double initialTime,
            double initialValue,
            double stepSize,
            int steps) {

        validate(function, initialTime, initialValue, stepSize, steps);

        List<Point> result = new ArrayList<>();
        double t = initialTime;
        double y = initialValue;

        result.add(new Point(t, y));

        for (int i = 0; i < steps; i++) {
            double nextY = y + stepSize * function.applyAsDouble(t, y);
            double nextT = initialTime + (i + 1) * stepSize;

            if (!Double.isFinite(nextY)) {
                throw new ArithmeticException("Numerical solution became non-finite.");
            }

            t = nextT;
            y = nextY;
            result.add(new Point(t, y));
        }

        return List.copyOf(result);
    }

    public static List<Point> midpoint(
            DoubleBinaryOperator function,
            double initialTime,
            double initialValue,
            double stepSize,
            int steps) {

        validate(function, initialTime, initialValue, stepSize, steps);

        List<Point> result = new ArrayList<>();
        double t = initialTime;
        double y = initialValue;

        result.add(new Point(t, y));

        for (int i = 0; i < steps; i++) {
            double k1 = function.applyAsDouble(t, y);
            double k2 = function.applyAsDouble(
                    t + stepSize / 2.0,
                    y + stepSize * k1 / 2.0
            );

            double nextY = y + stepSize * k2;
            double nextT = initialTime + (i + 1) * stepSize;

            if (!Double.isFinite(nextY)) {
                throw new ArithmeticException("Numerical solution became non-finite.");
            }

            t = nextT;
            y = nextY;
            result.add(new Point(t, y));
        }

        return List.copyOf(result);
    }

    public static List<Point> rungeKutta4(
            DoubleBinaryOperator function,
            double initialTime,
            double initialValue,
            double stepSize,
            int steps) {

        validate(function, initialTime, initialValue, stepSize, steps);

        List<Point> result = new ArrayList<>();
        double t = initialTime;
        double y = initialValue;

        result.add(new Point(t, y));

        for (int i = 0; i < steps; i++) {
            double k1 = function.applyAsDouble(t, y);

            double k2 = function.applyAsDouble(
                    t + stepSize / 2.0,
                    y + stepSize * k1 / 2.0
            );

            double k3 = function.applyAsDouble(
                    t + stepSize / 2.0,
                    y + stepSize * k2 / 2.0
            );

            double k4 = function.applyAsDouble(
                    t + stepSize,
                    y + stepSize * k3
            );

            double nextY = y + stepSize / 6.0
                    * (k1 + 2.0 * k2 + 2.0 * k3 + k4);

            double nextT = initialTime + (i + 1) * stepSize;

            if (!Double.isFinite(nextY)) {
                throw new ArithmeticException("Numerical solution became non-finite.");
            }

            t = nextT;
            y = nextY;
            result.add(new Point(t, y));
        }

        return List.copyOf(result);
    }

    private static void validate(
            DoubleBinaryOperator function,
            double initialTime,
            double initialValue,
            double stepSize,
            int steps) {

        Objects.requireNonNull(function, "Function cannot be null.");

        if (!Double.isFinite(initialTime)
                || !Double.isFinite(initialValue)
                || !Double.isFinite(stepSize)) {
            throw new IllegalArgumentException("Inputs must be finite.");
        }

        if (stepSize == 0.0) {
            throw new IllegalArgumentException("Step size cannot be zero.");
        }

        if (steps < 0) {
            throw new IllegalArgumentException("Steps cannot be negative.");
        }
    }
}
