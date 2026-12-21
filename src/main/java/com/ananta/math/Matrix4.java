package com.ananta.math;

public final class Matrix4 {

    private static final double EPSILON = 1e-12;
    private final double[][] values;

    // ==========================================
    // 1. CONSTRUCTOR AND VALIDATION
    // ==========================================

    public Matrix4(double[][] values) {
        if (values == null || values.length != 4) {
            throw new IllegalArgumentException(
                "Matrix4 must contain exactly 4 rows."
            );
        }

        this.values = new double[4][4];

        for (int i = 0; i < 4; i++) {
            if (values[i] == null || values[i].length != 4) {
                throw new IllegalArgumentException(
                    "Every Matrix4 row must contain exactly 4 elements."
                );
            }

            this.values[i] = values[i].clone();
        }
    }

    public double get(int row, int column) {
        return values[row][column];
    }

    // ==========================================
    // 2. BASIC MATRIX OPERATIONS
    // ==========================================

    public Matrix4 add(Matrix4 other) {
        double[][] result = new double[4][4];

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                result[i][j] = values[i][j] + other.values[i][j];
            }
        }

        return new Matrix4(result);
    }

    public Matrix4 subtract(Matrix4 other) {
        double[][] result = new double[4][4];

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                result[i][j] = values[i][j] - other.values[i][j];
            }
        }

        return new Matrix4(result);
    }

    public Matrix4 scale(double scalar) {
        double[][] result = new double[4][4];

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                result[i][j] = values[i][j] * scalar;
            }
        }

        return new Matrix4(result);
    }

    // ==========================================
    // 3. MATRIX MULTIPLICATION
    // ==========================================

    public Matrix4 multiply(Matrix4 other) {
        double[][] result = new double[4][4];

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                for (int k = 0; k < 4; k++) {
                    result[i][j] +=
                        values[i][k] * other.values[k][j];
                }
            }
        }

        return new Matrix4(result);
    }

    // ==========================================
    // 4. HOMOGENEOUS VECTOR TRANSFORMATION
    // ==========================================

    // Treats Vector3 as a point with homogeneous coordinate w = 1.
    public Vector3 transformPoint(Vector3 point) {
        double x = values[0][0] * point.x()
                 + values[0][1] * point.y()
                 + values[0][2] * point.z()
                 + values[0][3];

        double y = values[1][0] * point.x()
                 + values[1][1] * point.y()
                 + values[1][2] * point.z()
                 + values[1][3];

        double z = values[2][0] * point.x()
                 + values[2][1] * point.y()
                 + values[2][2] * point.z()
                 + values[2][3];

        double w = values[3][0] * point.x()
                 + values[3][1] * point.y()
                 + values[3][2] * point.z()
                 + values[3][3];

        if (Math.abs(w) < EPSILON) {
            throw new ArithmeticException(
                "Cannot transform point: homogeneous coordinate is zero."
            );
        }

        return new Vector3(x / w, y / w, z / w);
    }

    // Treats Vector3 as a direction with homogeneous coordinate w = 0.
    public Vector3 transformDirection(Vector3 direction) {
        return new Vector3(
            values[0][0] * direction.x()
                + values[0][1] * direction.y()
                + values[0][2] * direction.z(),

            values[1][0] * direction.x()
                + values[1][1] * direction.y()
                + values[1][2] * direction.z(),

            values[2][0] * direction.x()
                + values[2][1] * direction.y()
                + values[2][2] * direction.z()
        );
    }

    // ==========================================
    // 5. TRANSPOSE
    // ==========================================

    public Matrix4 transpose() {
        double[][] result = new double[4][4];

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                result[i][j] = values[j][i];
            }
        }

        return new Matrix4(result);
    }

    // ==========================================
    // 6. DETERMINANT
    // ==========================================

    public double determinant() {
        double[][] matrix = toArray();
        double determinant = 1.0;
        int sign = 1;

        for (int i = 0; i < 4; i++) {
            int pivot = i;

            for (int j = i + 1; j < 4; j++) {
                if (Math.abs(matrix[j][i]) >
                    Math.abs(matrix[pivot][i])) {
                    pivot = j;
                }
            }

            if (matrix[pivot][i] == 0.0) {
                return 0.0;
            }

            if (pivot != i) {
                double[] temp = matrix[i];
                matrix[i] = matrix[pivot];
                matrix[pivot] = temp;
                sign *= -1;
            }

            double pivotValue = matrix[i][i];
            determinant *= pivotValue;

            for (int j = i + 1; j < 4; j++) {
                double factor = matrix[j][i] / pivotValue;

                for (int k = i + 1; k < 4; k++) {
                    matrix[j][k] -= factor * matrix[i][k];
                }
            }
        }

        return sign * determinant;
    }

    // ==========================================
    // 7. MATRIX INVERSE
    // ==========================================

    public Matrix4 inverse() {
        double[][] augmented = new double[4][8];
        double matrixScale = 0.0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                augmented[i][j] = values[i][j];
                matrixScale = Math.max(
                    matrixScale, Math.abs(values[i][j])
                );
            }

            augmented[i][i + 4] = 1.0;
        }

        if (matrixScale == 0.0) {
            throw new ArithmeticException(
                "Zero matrix has no inverse."
            );
        }

        for (int i = 0; i < 4; i++) {
            int pivot = i;

            for (int j = i + 1; j < 4; j++) {
                if (Math.abs(augmented[j][i]) >
                    Math.abs(augmented[pivot][i])) {
                    pivot = j;
                }
            }

            if (Math.abs(augmented[pivot][i]) <=
                EPSILON * matrixScale) {
                throw new ArithmeticException(
                    "Matrix is singular or numerically near-singular."
                );
            }

            double[] temp = augmented[i];
            augmented[i] = augmented[pivot];
            augmented[pivot] = temp;

            double pivotValue = augmented[i][i];

            for (int j = 0; j < 8; j++) {
                augmented[i][j] /= pivotValue;
            }

            for (int j = 0; j < 4; j++) {
                if (j == i) continue;

                double factor = augmented[j][i];

                for (int k = 0; k < 8; k++) {
                    augmented[j][k] -=
                        factor * augmented[i][k];
                }
            }
        }

        double[][] result = new double[4][4];

        for (int i = 0; i < 4; i++) {
            System.arraycopy(
                augmented[i], 4, result[i], 0, 4
            );
        }

        return new Matrix4(result);
    }

    // ==========================================
    // 8. IDENTITY MATRIX
    // ==========================================

    public static Matrix4 identity() {
        return new Matrix4(new double[][] {
            {1, 0, 0, 0},
            {0, 1, 0, 0},
            {0, 0, 1, 0},
            {0, 0, 0, 1}
        });
    }

    // ==========================================
    // 9. TRANSLATION
    // ==========================================

    public static Matrix4 translation(double x, double y, double z) {
        return new Matrix4(new double[][] {
            {1, 0, 0, x},
            {0, 1, 0, y},
            {0, 0, 1, z},
            {0, 0, 0, 1}
        });
    }

    // ==========================================
    // 10. SCALING
    // ==========================================

    public static Matrix4 scaling(double x, double y, double z) {
        return new Matrix4(new double[][] {
            {x, 0, 0, 0},
            {0, y, 0, 0},
            {0, 0, z, 0},
            {0, 0, 0, 1}
        });
    }

    // ==========================================
    // 11. ROTATION MATRICES
    // Angles are in radians.
    // ==========================================

    public static Matrix4 rotationX(double angle) {
        double c = Math.cos(angle);
        double s = Math.sin(angle);

        return new Matrix4(new double[][] {
            {1, 0, 0, 0},
            {0, c, -s, 0},
            {0, s, c, 0},
            {0, 0, 0, 1}
        });
    }

    public static Matrix4 rotationY(double angle) {
        double c = Math.cos(angle);
        double s = Math.sin(angle);

        return new Matrix4(new double[][] {
            {c, 0, s, 0},
            {0, 1, 0, 0},
            {-s, 0, c, 0},
            {0, 0, 0, 1}
        });
    }

    public static Matrix4 rotationZ(double angle) {
        double c = Math.cos(angle);
        double s = Math.sin(angle);

        return new Matrix4(new double[][] {
            {c, -s, 0, 0},
            {s, c, 0, 0},
            {0, 0, 1, 0},
            {0, 0, 0, 1}
        });
    }

    // ==========================================
    // 12. ARRAY EXPORT
    // ==========================================

    public double[][] toArray() {
        double[][] copy = new double[4][4];

        for (int i = 0; i < 4; i++) {
            copy[i] = values[i].clone();
        }

        return copy;
    }

    // ==========================================
    // 13. STRING REPRESENTATION
    // ==========================================

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("Matrix4[\n");

        for (int i = 0; i < 4; i++) {
            result.append("  [");

            for (int j = 0; j < 4; j++) {
                result.append(values[i][j]);

                if (j < 3) result.append(", ");
            }

            result.append("]\n");
        }

        return result.append("]").toString();
    }
}
