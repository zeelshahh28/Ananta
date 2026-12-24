package com.ananta.cosmos;

import com.ananta.math.Vector3;
import com.ananta.physics.mechanics.NBodySimulator;
import com.ananta.physics.mechanics.Particle;
import java.util.List;

/** Convenience facade for Newtonian gravitational systems. */
public final class GravityModel {
    private GravityModel() { }
    public static Vector3 accelerationAt(Vector3 location, List<Particle> bodies, double softening) {
        if (location == null || bodies == null || !Double.isFinite(softening) || softening < 0)
            throw new IllegalArgumentException("Invalid gravity query.");
        Vector3 acceleration = new Vector3(0, 0, 0);
        for (Particle body : bodies) {
            Vector3 d = body.position().subtract(location);
            double r2 = d.dot(d) + softening*softening;
            if (r2 == 0) throw new ArithmeticException("Gravitational field singularity.");
            acceleration = acceleration.add(d.scale(NBodySimulator.G * body.mass() / (r2*Math.sqrt(r2))));
        }
        return acceleration;
    }
}
