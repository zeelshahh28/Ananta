package com.ananta.physics.mechanics;

import com.ananta.math.Vector3;
import java.util.Objects;

/** Newtonian point mass with position and velocity. */
public record Particle(double mass, Vector3 position, Vector3 velocity) {
    public Particle {
        if (!Double.isFinite(mass) || mass <= 0) throw new IllegalArgumentException("Mass must be positive and finite.");
        Objects.requireNonNull(position);
        Objects.requireNonNull(velocity);
    }
}
