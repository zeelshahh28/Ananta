package com.ananta.math;

public final class CoordinateTransforms {

    private CoordinateTransforms() {
        // Utility class: no instances required.
    }

    // ==========================================
    // 1. COORDINATE REPRESENTATIONS
    // ==========================================

    public record Cylindrical(
        double r,
        double theta,
        double z
    ) {}

    public record Spherical(
        double rho,
        double theta,
        double phi
    ) {}

    // ==========================================
    // 2. INPUT VALIDATION
    // ==========================================

    private static void requireFinite(double... values) {
        for (double value : values) {
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException(
                    "Coordinate values must be finite."
                );
            }
        }
    }

    // ==========================================
    // 3. CARTESIAN TO CYLINDRICAL
    // ==========================================

    public static Cylindrical toCylindrical(Vector3 point) {
        if (point == null) {
            throw new IllegalArgumentException(
                "Point cannot be null."
            );
        }

        requireFinite(point.x(), point.y(), point.z());

        double r = Math.hypot(point.x(), point.y());

        // At the Z-axis, azimuth is undefined.
        // We use zero as the conventional value.
        double theta = (r == 0.0)
            ? 0.0
            : Math.atan2(point.y(), point.x());

        return new Cylindrical(r, theta, point.z());
    }

    // ==========================================
    // 4. CYLINDRICAL TO CARTESIAN
    // ==========================================

    public static Vector3 fromCylindrical(
        double r,
        double theta,
        double z
    ) {
        requireFinite(r, theta, z);

        if (r < 0.0) {
            throw new IllegalArgumentException(
                "Cylindrical radius cannot be negative."
            );
        }

        return new Vector3(
            r * Math.cos(theta),
            r * Math.sin(theta),
            z
        );
    }

    // ==========================================
    // 5. CARTESIAN TO SPHERICAL
    // ==========================================

    public static Spherical toSpherical(Vector3 point) {
        if (point == null) {
            throw new IllegalArgumentException(
                "Point cannot be null."
            );
        }

        requireFinite(point.x(), point.y(), point.z());

        double rho = point.magnitude();

        // At the origin, both angles are undefined.
        // We use zero for both by convention.
        if (rho == 0.0) {
            return new Spherical(0.0, 0.0, 0.0);
        }

        // Azimuth angle from positive X-axis.
        double theta = Math.atan2(point.y(), point.x());

        // Polar angle measured down from positive Z-axis.
        double cosine = point.z() / rho;

        // Protect against floating-point rounding.
        cosine = Math.max(-1.0, Math.min(1.0, cosine));

        double phi = Math.acos(cosine);

        return new Spherical(rho, theta, phi);
    }

    // ==========================================
    // 6. SPHERICAL TO CARTESIAN
    // ==========================================

    public static Vector3 fromSpherical(
        double rho,
        double theta,
        double phi
    ) {
        requireFinite(rho, theta, phi);

        if (rho < 0.0) {
            throw new IllegalArgumentException(
                "Spherical radius cannot be negative."
            );
        }

        if (phi < 0.0 || phi > Math.PI) {
            throw new IllegalArgumentException(
                "Polar angle phi must be between 0 and PI radians."
            );
        }

        double sinPhi = Math.sin(phi);

        return new Vector3(
            rho * sinPhi * Math.cos(theta),
            rho * sinPhi * Math.sin(theta),
            rho * Math.cos(phi)
        );
    }

    // ==========================================
    // 7. CYLINDRICAL TO SPHERICAL
    // ==========================================

    public static Spherical cylindricalToSpherical(
        Cylindrical point
    ) {
        if (point == null) {
            throw new IllegalArgumentException(
                "Cylindrical coordinates cannot be null."
            );
        }

        Vector3 cartesian = fromCylindrical(
            point.r(), point.theta(), point.z()
        );

        return toSpherical(cartesian);
    }

    // ==========================================
    // 8. SPHERICAL TO CYLINDRICAL
    // ==========================================

    public static Cylindrical sphericalToCylindrical(
        Spherical point
    ) {
        if (point == null) {
            throw new IllegalArgumentException(
                "Spherical coordinates cannot be null."
            );
        }

        Vector3 cartesian = fromSpherical(
            point.rho(), point.theta(), point.phi()
        );

        return toCylindrical(cartesian);
    }
}
