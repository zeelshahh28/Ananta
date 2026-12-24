package com.ananta.quantum;

import com.ananta.math.ComplexNumber;
import java.util.Objects;

/** Finite-dimensional pure quantum state in an orthonormal basis. */
public final class QuantumState {
    private final ComplexNumber[] amplitudes;
    public QuantumState(ComplexNumber... amplitudes) {
        if (amplitudes == null || amplitudes.length == 0) throw new IllegalArgumentException("State cannot be empty.");
        this.amplitudes = amplitudes.clone();
        for (ComplexNumber a : this.amplitudes) Objects.requireNonNull(a, "Amplitude cannot be null.");
        double norm = normSquared();
        if (!Double.isFinite(norm) || norm == 0) throw new IllegalArgumentException("State must have finite non-zero norm.");
    }
    public int dimension() { return amplitudes.length; }
    public ComplexNumber amplitude(int index) { return amplitudes[index]; }
    public double[] probabilities() {
        double norm = normSquared();
        double[] p = new double[amplitudes.length];
        for (int i = 0; i < p.length; i++) {
            double m = amplitudes[i].magnitude();
            p[i] = m * m / norm;
        }
        return p;
    }
    public QuantumState normalized() {
        double norm = Math.sqrt(normSquared());
        ComplexNumber[] out = new ComplexNumber[amplitudes.length];
        for (int i = 0; i < out.length; i++) out[i] = amplitudes[i].scale(1.0 / norm);
        return new QuantumState(out);
    }
    private double normSquared() {
        double sum = 0;
        for (ComplexNumber a : amplitudes) { double m = a.magnitude(); sum += m*m; }
        return sum;
    }
}
