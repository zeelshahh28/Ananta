package com.ananta.math;

public record Quaternion(double w, double x, double y, double z) {

    // ==========================================
    // 1. BASIC ARITHMETIC
    // ==========================================

    public Quaternion add(Quaternion other) {
        return new Quaternion(
            w + other.w,
            x + other.x,
            y + other.y,
            z + other.z
        );
    }

    public Quaternion subtract(Quaternion other) {
        return new Quaternion(
            w - other.w,
            x - other.x,
            y - other.y,
            z - other.z
        );
    }

    public Quaternion scale(double scalar) {
        return new Quaternion(
            w * scalar,
            x * scalar,
            y * scalar,
            z * scalar
        );
    }

    // ==========================================
    // 2. HAMILTON PRODUCT
    // ==========================================

    public Quaternion multiply(Quaternion q) {
        return new Quaternion(
            w * q.w - x * q.x - y * q.y - z * q.z,

            w * q.x + x * q.w + y * q.z - z * q.y,

            w * q.y - x * q.z + y * q.w + z * q.x,

            w * q.z + x * q.y - y * q.x + z * q.w
        );
    }

    // ==========================================
    // 3. MAGNITUDE AND NORMALIZATION
    // ==========================================

    public double magnitude() {
        return Math.hypot(
            Math.hypot(w, x),
            Math.hypot(y, z)
        );
    }

    public Quaternion normalize() {
        double mag = magnitude();

        if (mag == 0.0) {
            throw new ArithmeticException(
                "Cannot normalize a zero quaternion."
            );
        }

        return scale(1.0 / mag);
    }

    // ==========================================
    // 4. CONJUGATE AND INVERSE
    // ==========================================

    public Quaternion conjugate() {
        return new Quaternion(w, -x, -y, -z);
    }

    public Quaternion inverse() {
        double mag = magnitude();

        if (mag == 0.0) {
            throw new ArithmeticException(
                "Zero quaternion has no inverse."
            );
        }

        return conjugate().scale(1.0 / (mag * mag));
    }

    // ==========================================
    // 5. AXIS-ANGLE CONSTRUCTION
    // ==========================================

    public static Quaternion fromAxisAngle(
        Vector3 axis,
        double angle
    ) {
        if (axis == null || !Double.isFinite(angle)) {
            throw new IllegalArgumentException(
                "Axis and angle must be valid."
            );
        }

        Vector3 unitAxis = axis.normalize();

        double halfAngle = angle / 2.0;
        double sin = Math.sin(halfAngle);

        return new Quaternion(
            Math.cos(halfAngle),
            unitAxis.x() * sin,
            unitAxis.y() * sin,
            unitAxis.z() * sin
        );
    }

    // ==========================================
    // 6. ROTATE A 3D VECTOR
    // ==========================================

    public Vector3 rotate(Vector3 vector) {
        if (vector == null) {
            throw new IllegalArgumentException(
                "Vector cannot be null."
            );
        }

        Quaternion unit = normalize();

        Quaternion pureVector = new Quaternion(
            0.0,
            vector.x(),
            vector.y(),
            vector.z()
        );

        Quaternion result = unit
            .multiply(pureVector)
            .multiply(unit.conjugate());

        return new Vector3(
            result.x(),
            result.y(),
            result.z()
        );
    }

    // ==========================================
    // 7. CONVERT TO 3x3 ROTATION MATRIX
    // ==========================================

    public Matrix3 toRotationMatrix() {
        Quaternion q = normalize();

        double w = q.w();
        double x = q.x();
        double y = q.y();
        double z = q.z();

        return new Matrix3(new double[][] {
            {
                1 - 2 * (y * y + z * z),
                2 * (x * y - z * w),
                2 * (x * z + y * w)
            },
            {
                2 * (x * y + z * w),
                1 - 2 * (x * x + z * z),
                2 * (y * z - x * w)
            },
            {
                2 * (x * z - y * w),
                2 * (y * z + x * w),
                1 - 2 * (x * x + y * y)
            }
        });
    }
}
