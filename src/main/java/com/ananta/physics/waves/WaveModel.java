package com.ananta.physics.waves;

/** Basic one-dimensional travelling sinusoidal wave. */
public final class WaveModel {
    private WaveModel() { }
    public static double displacement(double amplitude, double wavelength,
                                      double frequency, double x, double time,
                                      double phaseRadians) {
        if (!Double.isFinite(amplitude) || !Double.isFinite(wavelength) || wavelength <= 0
                || !Double.isFinite(frequency) || !Double.isFinite(x)
                || !Double.isFinite(time) || !Double.isFinite(phaseRadians))
            throw new IllegalArgumentException("Wave inputs must be finite; wavelength must be positive.");
        double k = 2.0 * Math.PI / wavelength;
        double omega = 2.0 * Math.PI * frequency;
        return amplitude * Math.sin(k * x - omega * time + phaseRadians);
    }
}
