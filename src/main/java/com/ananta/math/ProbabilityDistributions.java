package com.ananta.math;

/** Common probability density/mass and cumulative distribution functions. */
public final class ProbabilityDistributions {
    private ProbabilityDistributions() { }

    public static double normalPdf(double x,double mean,double standardDeviation) {
        if(!Double.isFinite(x)||!Double.isFinite(mean)||!Double.isFinite(standardDeviation)
                ||standardDeviation<=0) throw new IllegalArgumentException("Invalid normal distribution parameters.");
        double z=(x-mean)/standardDeviation;
        return Math.exp(-0.5*z*z)/(standardDeviation*Math.sqrt(2*Math.PI));
    }

    /** Normal CDF using a common polynomial approximation to erf. */
    public static double normalCdf(double x,double mean,double standardDeviation) {
        if(!Double.isFinite(x)||!Double.isFinite(mean)||!Double.isFinite(standardDeviation)
                ||standardDeviation<=0) throw new IllegalArgumentException("Invalid normal distribution parameters.");
        double z=(x-mean)/(standardDeviation*Math.sqrt(2.0));
        return 0.5*(1.0+erf(z));
    }

    public static double uniformPdf(double x,double lower,double upper) {
        validateInterval(lower,upper);
        return x>=lower&&x<=upper ? 1.0/(upper-lower) : 0.0;
    }

    public static double uniformCdf(double x,double lower,double upper) {
        validateInterval(lower,upper);
        if(Double.isNaN(x)) throw new IllegalArgumentException("x cannot be NaN.");
        return Math.max(0.0,Math.min(1.0,(x-lower)/(upper-lower)));
    }

    public static double bernoulliPmf(int outcome,double probability) {
        if(!Double.isFinite(probability)||probability<0||probability>1||(outcome!=0&&outcome!=1))
            throw new IllegalArgumentException("Bernoulli outcome must be 0 or 1 and p in [0,1].");
        return outcome==1?probability:1.0-probability;
    }

    private static void validateInterval(double lower,double upper) {
        if(!Double.isFinite(lower)||!Double.isFinite(upper)||lower>=upper)
            throw new IllegalArgumentException("Require finite lower < upper.");
    }

    private static double erf(double x) {
        double sign=Math.copySign(1.0,x);
        x=Math.abs(x);
        double t=1.0/(1.0+0.3275911*x);
        double y=1.0-(((((1.061405429*t-1.453152027)*t)+1.421413741)*t
                -0.284496736)*t+0.254829592)*t*Math.exp(-x*x);
        return sign*y;
    }
}
