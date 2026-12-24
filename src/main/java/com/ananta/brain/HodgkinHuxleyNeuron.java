package com.ananta.brain;

/**
 * Classical Hodgkin-Huxley membrane model.
 * State: membrane voltage V (mV), gates m/h/n (dimensionless).
 * Time is in ms; current density is microA/cm^2.
 */
public final class HodgkinHuxleyNeuron {
    public record State(double voltage, double m, double h, double n) { }

    private static final double C_M = 1.0;
    private static final double G_NA = 120.0, G_K = 36.0, G_L = 0.3;
    private static final double E_NA = 50.0, E_K = -77.0, E_L = -54.387;
    private State state = new State(-65.0, 0.052932, 0.596121, 0.317676);

    public State state() { return state; }

    public State step(double appliedCurrent, double dt) {
        if (!Double.isFinite(appliedCurrent) || !Double.isFinite(dt) || dt <= 0)
            throw new IllegalArgumentException("Current must be finite and dt positive.");
        double[] y = {state.voltage(), state.m(), state.h(), state.n()};
        double[] next = rk4(y, appliedCurrent, dt);
        state = new State(next[0], clamp(next[1]), clamp(next[2]), clamp(next[3]));
        return state;
    }

    private static double[] rk4(double[] y, double current, double dt) {
        double[] k1 = derivative(y, current);
        double[] k2 = derivative(add(y, k1, dt / 2), current);
        double[] k3 = derivative(add(y, k2, dt / 2), current);
        double[] k4 = derivative(add(y, k3, dt), current);
        double[] out = y.clone();
        for (int i = 0; i < 4; i++)
            out[i] += dt * (k1[i] + 2*k2[i] + 2*k3[i] + k4[i]) / 6.0;
        for (double v : out)
            if (!Double.isFinite(v)) throw new ArithmeticException("HH state diverged.");
        return out;
    }

    private static double[] derivative(double[] y, double current) {
        double v = y[0], m = y[1], h = y[2], n = y[3];
        double ina = G_NA * m*m*m*h * (v - E_NA);
        double ik = G_K * n*n*n*n * (v - E_K);
        double il = G_L * (v - E_L);
        return new double[] {
            (current - ina - ik - il) / C_M,
            alphaM(v) * (1-m) - betaM(v) * m,
            alphaH(v) * (1-h) - betaH(v) * h,
            alphaN(v) * (1-n) - betaN(v) * n
        };
    }

    private static double alphaN(double v) { double x = 10.0 - (v + 65.0); return 0.1 * xOverExpm1(x / 10.0); }
    private static double betaN(double v) { return 0.125 * Math.exp(-(v + 65.0) / 80.0); }
    private static double alphaM(double v) { double x = 25.0 - (v + 65.0); return xOverExpm1(x / 10.0); }
    private static double betaM(double v) { return 4.0 * Math.exp(-(v + 65.0) / 18.0); }
    private static double alphaH(double v) { return 0.07 * Math.exp(-(v + 65.0) / 20.0); }
    private static double betaH(double v) { return 1.0 / (Math.exp((30.0 - (v + 65.0)) / 10.0) + 1.0); }

    // Stable x/(exp(x)-1), including its removable singularity at x=0.
    private static double xOverExpm1(double x) {
        if (Math.abs(x) < 1e-7) return 1.0 - x / 2.0;
        return x / Math.expm1(x);
    }
    private static double[] add(double[] a, double[] b, double scale) {
        double[] out = a.clone();
        for (int i = 0; i < out.length; i++) out[i] += scale * b[i];
        return out;
    }
    private static double clamp(double x) { return Math.max(0.0, Math.min(1.0, x)); }
    public void reset() { state = new State(-65.0, 0.052932, 0.596121, 0.317676); }
}
