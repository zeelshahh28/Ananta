package com.ananta.math;

import java.util.SplittableRandom;
import java.util.function.DoubleUnaryOperator;

/** Reproducible one-dimensional Monte Carlo integration using uniform sampling. */
public final class MonteCarloIntegration {
    public record Estimate(double value,double standardError,long samples) { }
    private MonteCarloIntegration() { }

    public static Estimate integrate(DoubleUnaryOperator function,double lower,double upper,
                                      long samples,long seed) {
        if(function==null||!Double.isFinite(lower)||!Double.isFinite(upper)||lower>=upper||samples<2)
            throw new IllegalArgumentException("Invalid Monte Carlo integration inputs.");
        SplittableRandom random=new SplittableRandom(seed);
        double mean=0,m2=0;
        for(long i=1;i<=samples;i++) {
            double x=lower+(upper-lower)*random.nextDouble();
            double value=function.applyAsDouble(x);
            if(!Double.isFinite(value)) throw new ArithmeticException("Integrand returned a non-finite value.");
            double delta=value-mean;
            mean+=delta/i;
            m2+=delta*(value-mean);
        }
        double width=upper-lower;
        double estimate=width*mean;
        double standardError=width*Math.sqrt((m2/(samples-1))/samples);
        if(!Double.isFinite(estimate)||!Double.isFinite(standardError))
            throw new ArithmeticException("Monte Carlo estimate overflowed.");
        return new Estimate(estimate,standardError,samples);
    }
}
