package com.ananta.brain;

/**
 * Leaky integrate-and-fire neuron using a closed-form membrane update
 * for constant input current during each time step.
 * Units must be consistent; the default convention is mV, ms, nF, nA.
 */
public final class LeakyIntegrateAndFireNeuron {
    private final double restingPotential;
    private final double resetPotential;
    private final double thresholdPotential;
    private final double membraneResistance;
    private final double membraneTimeConstant;
    private double membranePotential;
    private boolean fired;

    public LeakyIntegrateAndFireNeuron(double restingPotential,
            double resetPotential, double thresholdPotential,
            double membraneResistance, double membraneTimeConstant) {
        if (!Double.isFinite(restingPotential) || !Double.isFinite(resetPotential)
                || !Double.isFinite(thresholdPotential)
                || !Double.isFinite(membraneResistance)
                || !Double.isFinite(membraneTimeConstant)
                || membraneResistance <= 0 || membraneTimeConstant <= 0
                || resetPotential >= thresholdPotential) {
            throw new IllegalArgumentException("Invalid LIF neuron parameters.");
        }
        this.restingPotential = restingPotential;
        this.resetPotential = resetPotential;
        this.thresholdPotential = thresholdPotential;
        this.membraneResistance = membraneResistance;
        this.membraneTimeConstant = membraneTimeConstant;
        this.membranePotential = restingPotential;
    }

    public boolean step(double inputCurrent, double dt) {
        if (!Double.isFinite(inputCurrent) || !Double.isFinite(dt) || dt <= 0) {
            throw new IllegalArgumentException("Current must be finite and dt positive.");
        }
        fired = false;
        double equilibrium = restingPotential + membraneResistance * inputCurrent;
        membranePotential = equilibrium
                + (membranePotential - equilibrium) * Math.exp(-dt / membraneTimeConstant);
        if (membranePotential >= thresholdPotential) {
            fired = true;
            membranePotential = resetPotential;
        }
        return fired;
    }

    public double membranePotential() { return membranePotential; }
    public boolean fired() { return fired; }
    public void reset() { membranePotential = resetPotential; fired = false; }
}
