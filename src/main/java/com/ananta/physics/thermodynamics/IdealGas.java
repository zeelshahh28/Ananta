package com.ananta.physics.thermodynamics;

/** Ideal-gas relations. SI units: Pa, m^3, mol, K. */
public final class IdealGas {
    public static final double GAS_CONSTANT = 8.31446261815324;
    private IdealGas() { }

    public static double pressure(double moles, double temperatureKelvin, double volumeCubicMetres) {
        validate(moles, temperatureKelvin, volumeCubicMetres);
        return moles * GAS_CONSTANT * temperatureKelvin / volumeCubicMetres;
    }
    public static double volume(double moles, double temperatureKelvin, double pressurePascals) {
        validate(moles, temperatureKelvin, pressurePascals);
        return moles * GAS_CONSTANT * temperatureKelvin / pressurePascals;
    }
    private static void validate(double n, double t, double denominator) {
        if (!Double.isFinite(n) || !Double.isFinite(t) || !Double.isFinite(denominator)
                || n <= 0 || t <= 0 || denominator <= 0)
            throw new IllegalArgumentException("All ideal-gas inputs must be positive and finite.");
    }
}
