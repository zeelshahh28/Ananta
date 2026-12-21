package com.ananta.math;

public record Vector3(double x, double y, double z) {

    // ==========================================
    // 1. BASIC VECTOR OPERATIONS
    // ==========================================

    public Vector3 add(Vector3 other) {
        return new Vector3(
            x + other.x,
            y + other.y,
            z + other.z
        );
    }

    public Vector3 subtract(Vector3 other) {
        return new Vector3(
            x - other.x,
            y - other.y,
            z - other.z
        );
    }

    public Vector3 scale(double scalar) {
        return new Vector3(
            x * scalar,
            y * scalar,
            z * scalar
        );
    }

    public Vector3 divide(double scalar) {
        if (scalar == 0.0) {
            throw new ArithmeticException(
                "Division by zero is not allowed."
            );
        }

        return new Vector3(
            x / scalar,
            y / scalar,
            z / scalar
        );
    }

    public Vector3 divide(Vector3 other) {
        throw new UnsupportedOperationException(
            "Vector division is not defined in standard vector algebra."
        );
    }

    // ==========================================
    // 2. DOT PRODUCT AND CROSS PRODUCT
    // ==========================================

    public double dot(Vector3 other) {
        return x * other.x
             + y * other.y
             + z * other.z;
    }

    public Vector3 cross(Vector3 other) {
        return new Vector3(
            y * other.z - z * other.y,
            z * other.x - x * other.z,
            x * other.y - y * other.x
        );
    }

    // ==========================================
    // 3. VECTOR MAGNITUDE AND NORMALIZATION
    // ==========================================

    public double magnitude() {
        return Math.hypot(Math.hypot(x, y), z);
    }

    // Converts the vector into a unit vector.
    public Vector3 normalize() {
        double mag = magnitude();

        if (mag == 0.0) {
            throw new ArithmeticException(
                "Cannot normalize a zero vector."
            );
        }

        return divide(mag);
    }

    // ==========================================
    // 4. ADVANCED VECTOR OPERATIONS
    // ==========================================

    // Returns the angle between two vectors in radians.
    public double angleBetween(Vector3 other) {
        double magA = magnitude();
        double magB = other.magnitude();

        if (magA == 0.0 || magB == 0.0) {
            throw new ArithmeticException(
                "Angle is undefined for a zero vector."
            );
        }

        double cosine = dot(other) / (magA * magB);

        // Prevent floating-point rounding errors.
        cosine = Math.max(-1.0, Math.min(1.0, cosine));

        return Math.acos(cosine);
    }

    // Projection of this vector onto another vector.
    public Vector3 projectionOnto(Vector3 other) {
        double denominator = other.dot(other);

        if (denominator == 0.0) {
            throw new ArithmeticException(
                "Cannot project onto a zero vector."
            );
        }

        double factor = dot(other) / denominator;

        return other.scale(factor);
    }

    // Perpendicular component of this vector
    // relative to another vector.
    public Vector3 rejectionFrom(Vector3 other) {
        return subtract(projectionOnto(other));
    }

    // Euclidean distance between two vectors.
    public double distanceTo(Vector3 other) {
        return subtract(other).magnitude();
    }

    // Linear interpolation between two vectors.
    // t = 0 gives this vector; t = 1 gives the other vector.
    // Values outside [0, 1] allow extrapolation.
    public Vector3 lerp(Vector3 other, double t) {
        return add(other.subtract(this).scale(t));
    }

    // ==========================================
    // 5. VECTOR TRIPLE PRODUCTS
    // ==========================================

    // Vector Triple Product: A × (B × C)
    // BAC-CAB identity.
    public Vector3 tripleProduct(Vector3 b, Vector3 c) {
        return b.scale(this.dot(c))
                .subtract(c.scale(this.dot(b)));
    }

    // Scalar Triple Product: A · (B × C)
    public double scalarTripleProduct(Vector3 b, Vector3 c) {
        return this.dot(b.cross(c));
    }

    // ==========================================
    // 6. STRING REPRESENTATION
    // ==========================================

    @Override
    public String toString() {
        return "Vector3[x=" + x
             + ", y=" + y
             + ", z=" + z + "]";
    }
}
