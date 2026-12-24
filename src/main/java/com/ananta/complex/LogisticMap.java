package com.ananta.complex;

import java.util.ArrayList;
import java.util.List;

/** Discrete logistic map x[n+1] = r*x[n]*(1-x[n]). */
public final class LogisticMap {
    private LogisticMap() { }
    public static List<Double> iterate(double r, double initial, int count) {
        if (!Double.isFinite(r) || !Double.isFinite(initial) || initial < 0 || initial > 1 || count < 0)
            throw new IllegalArgumentException("Require finite r, initial in [0,1], and non-negative count.");
        List<Double> values = new ArrayList<>(count + 1);
        double x = initial;
        values.add(x);
        for (int i = 0; i < count; i++) {
            x = r * x * (1.0 - x);
            if (!Double.isFinite(x)) throw new ArithmeticException("Map diverged.");
            values.add(x);
        }
        return List.copyOf(values);
    }
}
