package com.ananta.math;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Numerical RK4 solver for systems of first-order ODEs.
 *
 * dy/dt = f(t, y)
 */
public final class ODESystemSolver {

    private ODESystemSolver() {
    }

    @FunctionalInterface
    public interface DerivativeFunction {
        double[] compute(double t, double[] state);
    }

    public record Point(double t, double[] state) {
        public Point {
            state = state.clone();
        }

        @Override
        public double[] state() {
            return state.clone();
        }
    }

    public static List<Point> rungeKutta4(
            DerivativeFunction function,
            double initialTime,
            double[] initialState,
            double stepSize,
            int steps) {

        validate(function, initialTime, initialState, stepSize, steps);

        int dimensions = initialState.length;
        double[] state = initialState.clone();

        List<Point> results = new ArrayList<>();
        results.add(new Point(initialTime, state));

        for (int step = 0; step < steps; step++) {

            double t = initialTime + step * stepSize;

            double[] k1 = evaluate(function, t, state, dimensions);

            double[] k2 = evaluate(
                    function,
                    t + stepSize / 2.0,
                    addScaled(state, k1, stepSize / 2.0),
                    dimensions
            );

            double[] k3 = evaluate(
                    function,
                    t + stepSize / 2.0,
                    addScaled(state, k2, stepSize / 2.0),
                    dimensions
            );

            double[] k4 = evaluate(
                    function,
                    t + stepSize,
                    addScaled(state, k3, stepSize),
                    dimensions
            );

            for (int i = 0; i < dimensions; i++) {
                state[i] += stepSize / 6.0
                        * (k1[i] + 2.0 * k2[i] + 2.0 * k3[i] + k4[i]);

                if (!Double.isFinite(state[i])) {
                    throw new ArithmeticException(
                            "Numerical solution became non-finite."
                    );
                }
            }

            results.add(new Point(initialTime + (step + 1) * stepSize, state));
        }

        return List.copyOf(results);
    }

    private static double[] evaluate(
            DerivativeFunction function,
            double t,
            double[] state,
            int dimensions) {

        double[] derivative = function.compute(t, state.clone());

        if (derivative == null || derivative.length != dimensions) {
            throw new IllegalArgumentException(
                    "Derivative dimension must match state dimension."
            );
        }

        for (double value : derivative) {
            if (!Double.isFinite(value)) {
                throw new ArithmeticException(
                        "Derivative contains non-finite values."
                );
            }
        }

        return derivative.clone();
    }

    private static double[] addScaled(
            double[] state,
            double[] derivative,
            double scale) {

        double[] result = new double[state.length];

        for (int i = 0; i < state.length; i++) {
            result[i] = state[i] + scale * derivative[i];
        }

        return result;
    }

    private static void validate(
            DerivativeFunction function,
            double initialTime,
            double[] initialState,
            double stepSize,
            int steps) {

        Objects.requireNonNull(function, "Function cannot be null.");

        if (!Double.isFinite(initialTime)
                || !Double.isFinite(stepSize)) {
            throw new IllegalArgumentException(
                    "Time and step size must be finite."
            );
        }

        if (initialState == null || initialState.length == 0) {
            throw new IllegalArgumentException(
                    "Initial state cannot be null or empty."
            );
        }

        for (double value : initialState) {
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException(
                        "Initial state must contain finite values."
                );
            }
        }

        if (stepSize == 0.0) {
            throw new IllegalArgumentException("Step size cannot be zero.");
        }

        if (steps < 0) {
            throw new IllegalArgumentException("Steps cannot be negative.");
        }
    }
}
