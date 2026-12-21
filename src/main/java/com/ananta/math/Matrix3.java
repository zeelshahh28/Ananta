package com.ananta.math;

public final class Matrix3 {

    private static final double EPSILON = 1e-12;

    private final double[][] values;

    // ==========================================
    // 1. CONSTRUCTOR AND VALIDATION
    // ==========================================

    public Matrix3(double[][] values) {
        if (values == null || values.length != 3) {
            throw new IllegalArgumentException(
                "Matrix3 must contain exactly 3 rows."
            );
        }

        for (double[] row : values) {
            if (row == null || row.length != 3) {
                throw new IllegalArgumentException(
                    "Every Matrix3 row must contain exactly 3 elements."
                );
            }
        }

        this.values = new double[3][3];

        for (int i = 0; i < 3; i++) {
            this.values[i] = values[i].clone();
        }
    }

    public double get(int row, int column) {
        return values[row][column];
    }

    // ==========================================
    // 2. BASIC MATRIX OPERATIONS
    // ==========================================

    public Matrix3 add(Matrix3 other) {
        double[][] result = new double[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                result[i][j] = values[i][j] + other.values[i][j];
            }
        }

        return new Matrix3(result);
    }

    public Matrix3 subtract(Matrix3 other) {
        double[][] result = new double[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                result[i][j] = values[i][j] - other.values[i][j];
            }
        }

        return new Matrix3(result);
    }

    public Matrix3 scale(double scalar) {
        double[][] result = new double[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                result[i][j] = values[i][j] * scalar;
            }
        }

        return new Matrix3(result);
    }

    // ==========================================
    // 3. MATRIX MULTIPLICATION
    // ==========================================

    public Matrix3 multiply(Matrix3 other) {
        double[][] result = new double[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 3; k++) {
                    result[i][j] +=
                        values[i][k] * other.values[k][j];
                }
            }
        }

        return new Matrix3(result);
    }

    // ==========================================
    // 4. MATRIX-VECTOR MULTIPLICATION
    // ==========================================

    public Vector3 multiply(Vector3 vector) {
        return new Vector3(
            values[0][0] * vector.x()
                + values[0][1] * vector.y()
                + values[0][2] * vector.z(),

            values[1][0] * vector.x()
                + values[1][1] * vector.y()
                + values[1][2] * vector.z(),

            values[2][0] * vector.x()
                + values[2][1] * vector.y()
                + values[2][2] * vector.z()
        );
    }

    // ==========================================
    // 5. TRANSPOSE
    // ==========================================

    public Matrix3 transpose() {
        double[][] result = new double[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                result[i][j] = values[j][i];
            }
        }

        return new Matrix3(result);
    }

    // ==========================================
    // 6. DETERMINANT
    // ==========================================

    public double determinant() {
        double a = values[0][0];
        double b = values[0][1];
        double c = values[0][2];

        double d = values[1][0];
        double e = values[1][1];
        double f = values[1][2];

        double g = values[2][0];
        double h = values[2][1];
        double i = values[2][2];

        return a * (e * i - f * h)
             - b * (d * i - f * g)
             + c * (d * h - e * g);
    }

    // ==========================================
    // 7. MATRIX INVERSE
    // ==========================================

    public Matrix3 inverse() {
        double determinant = determinant();
        double scale = 0.0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                scale = Math.max(scale, Math.abs(values[i][j]));
            }
        }

        if (scale == 0.0 ||
            Math.abs(determinant) <= EPSILON * scale * scale * scale) {
            throw new ArithmeticException(
                "Matrix is singular or numerically near-singular; inverse does not exist reliably."
            );
        }

        double a = values[0][0];
        double b = values[0][1];
        double c = values[0][2];

        double d = values[1][0];
        double e = values[1][1];
        double f = values[1][2];

        double g = values[2][0];
        double h = values[2][1];
        double i = values[2][2];

        double[][] result = {
            {
                e * i - f * h,
                c * h - b * i,
                b * f - c * e
            },
            {
                f * g - d * i,
                a * i - c * g,
                c * d - a * f
            },
            {
                d * h - e * g,
                b * g - a * h,
                a * e - b * d
            }
        };

        return new Matrix3(result).scale(1.0 / determinant);
    }

    // ==========================================
    // 8. IDENTITY MATRIX
    // ==========================================

    public static Matrix3 identity() {
        return new Matrix3(new double[][] {
            {1, 0, 0},
            {0, 1, 0},
            {0, 0, 1}
        });
    }

    // ==========================================
    // 9. ARRAY EXPORT
    // ==========================================

    public double[][] toArray() {
        double[][] copy = new double[3][3];

        for (int i = 0; i < 3; i++) {
            copy[i] = values[i].clone();
        }

        return copy;
    }

    // ==========================================
    // 10. STRING REPRESENTATION
    // ==========================================

    @Override
    public String toString() {
        return "Matrix3[\n"
            + "  [" + values[0][0] + ", " + values[0][1] + ", " + values[0][2] + "],\n"
            + "  [" + values[1][0] + ", " + values[1][1] + ", " + values[1][2] + "],\n"
            + "  [" + values[2][0] + ", " + values[2][1] + ", " + values[2][2] + "]\n"
            + "]";
    }
}
