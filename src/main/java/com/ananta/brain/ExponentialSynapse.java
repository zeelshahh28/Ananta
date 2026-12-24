package com.ananta.brain;

/** First-order conductance-based synapse with exponential decay. */
public final class ExponentialSynapse {
    private final double decayTimeConstant;
    private final double maximumConductance;
    private final double reversalPotential;
    private double conductance;

    public ExponentialSynapse(double decayTimeConstant, double maximumConductance,
                              double reversalPotential) {
        if (!Double.isFinite(decayTimeConstant) || decayTimeConstant <= 0
                || !Double.isFinite(maximumConductance) || maximumConductance < 0
                || !Double.isFinite(reversalPotential))
            throw new IllegalArgumentException("Invalid synapse parameters.");
        this.decayTimeConstant = decayTimeConstant;
        this.maximumConductance = maximumConductance;
        this.reversalPotential = reversalPotential;
    }
    public void trigger() { conductance = maximumConductance; }
    public void step(double dt) {
        if (!Double.isFinite(dt) || dt < 0) throw new IllegalArgumentException("dt must be non-negative.");
        conductance *= Math.exp(-dt / decayTimeConstant);
    }
    public double current(double membranePotential) {
        if (!Double.isFinite(membranePotential)) throw new IllegalArgumentException("Voltage must be finite.");
        return conductance * (reversalPotential - membranePotential);
    }
    public double conductance() { return conductance; }
}
