package com.ananta.physics.mechanics;

import com.ananta.math.Vector3;
import java.util.ArrayList;
import java.util.List;

/**
 * Newtonian gravitational N-body integrator using velocity Verlet.
 * SI units: kg, m, s. Softening avoids singular accelerations at zero separation.
 */
public final class NBodySimulator {
    public static final double G = 6.67430e-11;
    private NBodySimulator() { }

    public static List<List<Particle>> simulate(List<Particle> initial, double dt,
                                                 int steps, double softening) {
        if (initial == null || initial.isEmpty() || !Double.isFinite(dt) || dt <= 0
                || steps < 0 || !Double.isFinite(softening) || softening < 0)
            throw new IllegalArgumentException("Invalid N-body simulation inputs.");
        List<Particle> state = List.copyOf(initial);
        List<List<Particle>> history = new ArrayList<>();
        history.add(state);
        for (int step = 0; step < steps; step++) {
            Vector3[] a0 = accelerations(state, softening);
            List<Particle> half = new ArrayList<>();
            for (int i = 0; i < state.size(); i++) {
                Particle p = state.get(i);
                Vector3 nextPosition = p.position().add(p.velocity().scale(dt))
                        .add(a0[i].scale(0.5 * dt * dt));
                half.add(new Particle(p.mass(), nextPosition, p.velocity()));
            }
            Vector3[] a1 = accelerations(half, softening);
            List<Particle> next = new ArrayList<>();
            for (int i = 0; i < state.size(); i++) {
                Particle p = state.get(i);
                Vector3 nextVelocity = p.velocity().add(a0[i].add(a1[i]).scale(0.5 * dt));
                next.add(new Particle(p.mass(), half.get(i).position(), nextVelocity));
            }
            state = List.copyOf(next);
            history.add(state);
        }
        return List.copyOf(history);
    }

    private static Vector3[] accelerations(List<Particle> particles, double softening) {
        Vector3[] a = new Vector3[particles.size()];
        for (int i = 0; i < a.length; i++) a[i] = new Vector3(0, 0, 0);
        for (int i = 0; i < particles.size(); i++) {
            for (int j = i + 1; j < particles.size(); j++) {
                Particle pi = particles.get(i), pj = particles.get(j);
                Vector3 delta = pj.position().subtract(pi.position());
                double r2 = delta.dot(delta) + softening * softening;
                if (r2 == 0) throw new ArithmeticException("Coincident particles require non-zero softening.");
                double invR3 = 1.0 / (r2 * Math.sqrt(r2));
                a[i] = a[i].add(delta.scale(G * pj.mass() * invR3));
                a[j] = a[j].subtract(delta.scale(G * pi.mass() * invR3));
            }
        }
        return a;
    }
}
