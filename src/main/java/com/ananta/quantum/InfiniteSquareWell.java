package com.ananta.quantum;

/**
 * One-dimensional infinite square well on 0 < x < L.
 * Returns normalized stationary eigenfunctions and energies.
 */
public final class InfiniteSquareWell {
    public static final double HBAR = 1.054571817e-34;
    private static final double H = 6.62607015e-34;
    private InfiniteSquareWell() { }

    public static double wavefunction(int n, double x, double length) {
        validate(n, length);
        if (!Double.isFinite(x)) throw new IllegalArgumentException("x must be finite.");
        if (x <= 0 || x >= length) return 0.0;
        return Math.sqrt(2.0 / length) * Math.sin(n * Math.PI * x / length);
    }
    public static double probabilityDensity(int n, double x, double length) {
        double psi = wavefunction(n, x, length);
        return psi * psi;
    }
    public static double energyJoules(int n, double massKg, double lengthMetres) {
        validate(n, lengthMetres);
        if (!Double.isFinite(massKg) || massKg <= 0) throw new IllegalArgumentException("Mass must be positive.");
        return n*n*H*H / (8.0 * massKg * lengthMetres * lengthMetres);
    }
    private static void validate(int n, double length) {
        if (n < 1 || !Double.isFinite(length) || length <= 0)
            throw new IllegalArgumentException("Quantum number and well length are invalid.");
    }
}
