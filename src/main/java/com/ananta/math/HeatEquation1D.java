package com.ananta.math;

/**
 * Explicit FTCS solver for u_t = diffusivity * u_xx on a uniform 1D grid.
 * Dirichlet boundary values are held fixed. Stability requires r=alpha*dt/dx^2 <= 1/2.
 */
public final class HeatEquation1D {
    public record Result(double dx,double dt,double[][] values) {
        public Result {
            double[][] copy=new double[values.length][];
            for(int i=0;i<values.length;i++) copy[i]=values[i].clone();
            values=copy;
        }
        @Override public double[][] values() {
            double[][] copy=new double[values.length][];
            for(int i=0;i<values.length;i++) copy[i]=values[i].clone();
            return copy;
        }
    }
    private HeatEquation1D() { }

    public static Result solve(double[] initial,double diffusivity,double length,
                               double dt,int timeSteps,double leftBoundary,double rightBoundary) {
        if(initial==null||initial.length<3||!Double.isFinite(diffusivity)||diffusivity<=0
                ||!Double.isFinite(length)||length<=0||!Double.isFinite(dt)||dt<=0
                ||timeSteps<0||!Double.isFinite(leftBoundary)||!Double.isFinite(rightBoundary))
            throw new IllegalArgumentException("Invalid heat-equation inputs.");
        double dx=length/(initial.length-1);
        double r=diffusivity*dt/(dx*dx);
        if(r>0.5+1e-14) throw new IllegalArgumentException("Explicit FTCS stability condition violated: alpha*dt/dx^2 must be <= 0.5.");
        double[][] history=new double[timeSteps+1][initial.length];
        for(int i=0;i<initial.length;i++) {
            if(!Double.isFinite(initial[i])) throw new IllegalArgumentException("Initial values must be finite.");
            history[0][i]=initial[i];
        }
        history[0][0]=leftBoundary;
        history[0][initial.length-1]=rightBoundary;
        for(int t=0;t<timeSteps;t++) {
            double[] previous=history[t],next=history[t+1];
            next[0]=leftBoundary; next[next.length-1]=rightBoundary;
            for(int i=1;i<next.length-1;i++)
                next[i]=previous[i]+r*(previous[i-1]-2*previous[i]+previous[i+1]);
            for(double v:next) if(!Double.isFinite(v)) throw new ArithmeticException("Heat solver diverged.");
        }
        return new Result(dx,dt,history);
    }
}
