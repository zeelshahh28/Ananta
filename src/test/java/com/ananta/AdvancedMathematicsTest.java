package com.ananta;

import com.ananta.math.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AdvancedMathematicsTest {
    private static final double TOL=1e-8;

    @Test void tensorStoresAndRetrievesValues() {
        Tensor3 tensor=new Tensor3(2,2,2);
        tensor.set(1,0,1,7.5);
        assertEquals(7.5,tensor.get(1,0,1),TOL);
    }
    @Test void tensorAdditionAndNorm() {
        Tensor3 a=new Tensor3(1,1,2,new double[]{3,4});
        Tensor3 b=new Tensor3(1,1,2,new double[]{1,2});
        assertEquals(Math.sqrt(52),a.add(b).frobeniusNorm(),TOL);
    }
    @Test void tensorDefensivelyCopiesInput() {
        double[] data={1,2,3,4,5,6,7,8};
        Tensor3 tensor=new Tensor3(2,2,2,data);
        data[0]=99;
        assertEquals(1,tensor.get(0,0,0),TOL);
    }
    @Test void tensorRejectsInvalidIndex() {
        Tensor3 tensor=new Tensor3(1,1,1);
        assertThrows(IndexOutOfBoundsException.class,()->tensor.get(1,0,0));
    }
    @Test void fourierInverseReconstructsComplexSignal() {
        ComplexNumber[] input={new ComplexNumber(1,0),new ComplexNumber(2,-1),
                new ComplexNumber(-1,0.5),new ComplexNumber(0,2)};
        ComplexNumber[] output=FourierTransform.inverse(FourierTransform.forward(input));
        for(int i=0;i<input.length;i++) {
            assertEquals(input[i].real(),output[i].real(),TOL);
            assertEquals(input[i].imaginary(),output[i].imaginary(),TOL);
        }
    }
    @Test void fourierConstantSignalHasOnlyDcComponent() {
        ComplexNumber[] input={new ComplexNumber(2,0),new ComplexNumber(2,0),
                new ComplexNumber(2,0),new ComplexNumber(2,0)};
        ComplexNumber[] spectrum=FourierTransform.forward(input);
        assertEquals(8,spectrum[0].real(),TOL);
        for(int i=1;i<4;i++) assertEquals(0,spectrum[i].magnitude(),TOL);
    }
    @Test void normalPdfAtMeanIsCorrect() {
        assertEquals(1/Math.sqrt(2*Math.PI),ProbabilityDistributions.normalPdf(0,0,1),1e-7);
    }
    @Test void normalCdfAtMeanIsHalf() {
        assertEquals(0.5,ProbabilityDistributions.normalCdf(0,0,1),1e-7);
    }
    @Test void uniformCdfBoundaries() {
        assertEquals(0,ProbabilityDistributions.uniformCdf(0,0,2),TOL);
        assertEquals(0.5,ProbabilityDistributions.uniformCdf(1,0,2),TOL);
        assertEquals(1,ProbabilityDistributions.uniformCdf(3,0,2),TOL);
    }
    @Test void bernoulliProbabilitiesAreComplementary() {
        assertEquals(1,ProbabilityDistributions.bernoulliPmf(0,0.3)
                +ProbabilityDistributions.bernoulliPmf(1,0.3),TOL);
    }
    @Test void monteCarloIsReproducibleForSameSeed() {
        var a=MonteCarloIntegration.integrate(x->x*x,0,1,100_000,42);
        var b=MonteCarloIntegration.integrate(x->x*x,0,1,100_000,42);
        assertEquals(a.value(),b.value(),0);
        assertEquals(a.standardError(),b.standardError(),0);
    }
    @Test void monteCarloApproximatesIntegral() {
        var estimate=MonteCarloIntegration.integrate(x->x,0,2,200_000,7);
        assertEquals(2,estimate.value(),0.015);
        assertEquals(200_000,estimate.samples());
    }
    @Test void heatEquationPreservesFixedBoundaries() {
        double[] initial={0,1,1,1,0};
        var result=HeatEquation1D.solve(initial,1,1,0.02,10,0,0);
        double[][] values=result.values();
        for(double[] row:values) {
            assertEquals(0,row[0],TOL);
            assertEquals(0,row[row.length-1],TOL);
        }
    }
    @Test void heatEquationDiffusesCentralPeak() {
        double[] initial={0,0,1,0,0};
        var result=HeatEquation1D.solve(initial,1,1,0.02,1,0,0);
        assertTrue(result.values()[1][2]<1);
    }
    @Test void heatEquationRejectsUnstableTimeStep() {
        double[] initial={0,1,0};
        assertThrows(IllegalArgumentException.class,
                ()->HeatEquation1D.solve(initial,1,1,0.3,1,0,0));
    }
}
