package com.ananta;

import com.ananta.brain.*;
import com.ananta.complex.*;
import com.ananta.cosmos.GravityModel;
import com.ananta.math.*;
import com.ananta.physics.electromagnetism.ElectricField;
import com.ananta.physics.mechanics.*;
import com.ananta.physics.thermodynamics.IdealGas;
import com.ananta.physics.waves.WaveModel;
import com.ananta.quantum.*;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ScientificDomainTest {

    @Test
    void lifNeuronIntegratesAndFires() {
        var neuron = new LeakyIntegrateAndFireNeuron(-65, -70, -50, 10, 10);

        boolean fired = false;

        for (int i = 0; i < 100; i++) {
            if (neuron.step(3, 1)) {
                fired = true;
                break;
            }
        }

        assertTrue(fired);
        assertEquals(-70, neuron.membranePotential(), 1e-12);
    }

    @Test
    void hodgkinHuxleyRemainsFinite() {
        var neuron = new HodgkinHuxleyNeuron();
        for (int i = 0; i < 1000; i++) neuron.step(10, 0.01);

        assertTrue(Double.isFinite(neuron.state().voltage()));
        assertTrue(neuron.state().m() >= 0 && neuron.state().m() <= 1);
    }

    @Test
    void synapseDecays() {
        var synapse = new ExponentialSynapse(5, 2, 0);
        synapse.trigger();
        synapse.step(5);

        assertEquals(2 / Math.E, synapse.conductance(), 1e-12);
    }

    @Test
    void electricFieldFromPositiveChargePointsOutward() {
        var q = new ElectricField.PointCharge(1e-9, new Vector3(0, 0, 0));

        assertTrue(ElectricField.at(new Vector3(1, 0, 0), List.of(q)).x() > 0);
    }

    @Test
    void idealGasPressure() {
        assertEquals(8.31446261815324 * 300,
                IdealGas.pressure(1, 300, 1), 1e-9);
    }

    @Test
    void waveHasZeroAtZeroPhaseAndPosition() {
        assertEquals(0, WaveModel.displacement(2, 4, 1, 0, 0, 0), 1e-12);
    }

    @Test
    void quantumProbabilitiesNormalize() {
        var state = new QuantumState(
                new ComplexNumber(1, 0),
                new ComplexNumber(0, 1));

        double[] p = state.probabilities();

        assertEquals(1, p[0] + p[1], 1e-12);
    }

    @Test
    void infiniteWellGroundStateHasExpectedNodeBoundary() {
        assertEquals(0, InfiniteSquareWell.wavefunction(1, 0, 1), 1e-12);
        assertEquals(0, InfiniteSquareWell.wavefunction(1, 1, 1), 1e-12);

        assertTrue(InfiniteSquareWell.energyJoules(2, 9.1e-31, 1e-9)
                > InfiniteSquareWell.energyJoules(1, 9.1e-31, 1e-9));
    }

    @Test
    void logisticMapStaysInUnitIntervalForStandardParameter() {
        var values = LogisticMap.iterate(3.8, 0.2, 1000);

        assertTrue(values.stream().allMatch(v -> v >= 0 && v <= 1));
    }

    @Test
    void kuramotoOrderParameterIsOneForIdenticalPhases() {
        assertEquals(1,
                KuramotoModel.orderParameter(new double[]{0.4, 0.4, 0.4}), 1e-12);
    }

    @Test
    void numericalDifferentiationApproximatesCosDerivative() {
        assertEquals(-Math.sin(0.7),
                NumericalDifferentiation.centralDifference(Math::cos, 0.7, 1e-5),
                1e-9);
    }

    @Test
    void descriptiveStatistics() {
        var stats = new DescriptiveStatistics(1, 2, 3, 4, 5);

        assertEquals(3, stats.mean(), 1e-12);
        assertEquals(3, stats.median(), 1e-12);
        assertEquals(2.5, stats.variance(), 1e-12);
    }

    @Test
    void nBodyTwoParticlePositionsRemainFinite() {
        var bodies = List.of(
                new Particle(1e20, new Vector3(-1e6, 0, 0), new Vector3(0, 0, 0)),
                new Particle(1e20, new Vector3(1e6, 0, 0), new Vector3(0, 0, 0))
        );

        var history = NBodySimulator.simulate(bodies, 1, 10, 1);

        assertEquals(11, history.size());
        assertTrue(Double.isFinite(history.get(10).get(0).position().x()));
    }

    @Test
    void gravityFieldPointsTowardMass() {
        var body = new Particle(1e20,
                new Vector3(0, 0, 0),
                new Vector3(0, 0, 0));

        assertTrue(GravityModel.accelerationAt(
                new Vector3(1e6, 0, 0), List.of(body), 0).x() < 0);
    }
}
