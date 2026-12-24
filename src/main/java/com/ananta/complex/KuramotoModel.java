package com.ananta.complex;

/** All-to-all Kuramoto phase-oscillator model with explicit Euler integration. */
public final class KuramotoModel {
    private KuramotoModel() { }
    public static double[] step(double[] phases, double[] naturalFrequencies,
                                double coupling, double dt) {
        if (phases == null || naturalFrequencies == null || phases.length == 0
                || phases.length != naturalFrequencies.length
                || !Double.isFinite(coupling) || !Double.isFinite(dt) || dt <= 0)
            throw new IllegalArgumentException("Invalid Kuramoto model inputs.");
        int n = phases.length;
        double[] next = new double[n];
        for (int i = 0; i < n; i++) {
            if (!Double.isFinite(phases[i]) || !Double.isFinite(naturalFrequencies[i]))
                throw new IllegalArgumentException("Phases and frequencies must be finite.");
            double interaction = 0;
            for (int j = 0; j < n; j++) interaction += Math.sin(phases[j] - phases[i]);
            next[i] = phases[i] + dt * (naturalFrequencies[i] + coupling * interaction / n);
        }
        return next;
    }
    public static double orderParameter(double[] phases) {
        if (phases == null || phases.length == 0) throw new IllegalArgumentException("Phases cannot be empty.");
        double real = 0, imaginary = 0;
        for (double phase : phases) {
            if (!Double.isFinite(phase)) throw new IllegalArgumentException("Phases must be finite.");
            real += Math.cos(phase);
            imaginary += Math.sin(phase);
        }
        return Math.hypot(real, imaginary) / phases.length;
    }
}
