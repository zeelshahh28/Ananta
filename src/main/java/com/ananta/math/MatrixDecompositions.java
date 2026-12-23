package com.ananta.math;

/**
 * Advanced matrix decomposition algorithms.
 *
 * Initial implementation: LU and Cholesky decomposition.
 */
public final class MatrixDecompositions {

    private static final double EPSILON = 1e-12;

    private MatrixDecompositions() {
    }

    public record LU(double[][] lower, double[][] upper, int[] permutation) {
        public LU {
            lower = copy(lower);
            upper = copy(upper);
            permutation = permutation.clone();
        }

        @Override
        public double[][] lower() {
            return copy(lower);
        }

        @Override
        public double[][] upper() {
            return copy(upper);
        }

        @Override
        public int[] permutation() {
            return permutation.clone();
        }
    }

    public static LU luDecomposition(double[][] matrix) {
        validateSquare(matrix);

        int n = matrix.length;
        double[][] u = copy(matrix);
        double[][] l = identity(n);
        int[] permutation = new int[n];

        for (int i = 0; i < n; i++) {
            permutation[i] = i;
        }

        for (int k = 0; k < n; k++) {
            int pivot = k;

            for (int i = k + 1; i < n; i++) {
                if (Math.abs(u[i][k]) > Math.abs(u[pivot][k])) {
                    pivot = i;
                }
            }

            if (Math.abs(u[pivot][k]) < EPSILON) {
                throw new ArithmeticException("Matrix is singular.");
            }

            if (pivot != k) {
                double[] temp = u[k];
                u[k] = u[pivot];
                u[pivot] = temp;

                int tempIndex = permutation[k];
                permutation[k] = permutation[pivot];
                permutation[pivot] = tempIndex;

                for (int j = 0; j < k; j++) {
                    double tempValue = l[k][j];
                    l[k][j] = l[pivot][j];
                    l[pivot][j] = tempValue;
                }
            }

            for (int i = k + 1; i < n; i++) {
                l[i][k] = u[i][k] / u[k][k];

                for (int j = k; j < n; j++) {
                    u[i][j] -= l[i][k] * u[k][j];
                }
            }
        }

        return new LU(l, u, permutation);
    }

    public static double[][] choleskyDecomposition(double[][] matrix) {
        validateSquare(matrix);

        int n = matrix.length;
        double[][] l = new double[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {

                if (Math.abs(matrix[i][j] - matrix[j][i]) > EPSILON) {
                    throw new IllegalArgumentException(
                            "Matrix must be symmetric."
                    );
                }

                double sum = matrix[i][j];

                for (int k = 0; k < j; k++) {
                    sum -= l[i][k] * l[j][k];
                }

                if (i == j) {
                    if (sum <= EPSILON) {
                        throw new ArithmeticException(
                                "Matrix must be positive definite."
                        );
                    }

                    l[i][j] = Math.sqrt(sum);
                } else {
                    l[i][j] = sum / l[j][j];
                }
            }
        }

        return l;
    }

    public static int rank(double[][] matrix) {
        validateRectangular(matrix);

        double[][] a = copy(matrix);
        int rows = a.length;
        int columns = a[0].length;
        int rank = 0;

        for (int column = 0; column < columns && rank < rows; column++) {
            int pivot = rank;

            for (int i = rank + 1; i < rows; i++) {
                if (Math.abs(a[i][column]) > Math.abs(a[pivot][column])) {
                    pivot = i;
                }
            }

            if (Math.abs(a[pivot][column]) < EPSILON) {
                continue;
            }

            double[] temp = a[rank];
            a[rank] = a[pivot];
            a[pivot] = temp;

            double divisor = a[rank][column];

            for (int j = column; j < columns; j++) {
                a[rank][j] /= divisor;
            }

            for (int i = rank + 1; i < rows; i++) {
                double factor = a[i][column];

                for (int j = column; j < columns; j++) {
                    a[i][j] -= factor * a[rank][j];
                }
            }

            rank++;
        }

        return rank;
    }

    private static void validateSquare(double[][] matrix) {
        validateRectangular(matrix);

        if (matrix.length != matrix[0].length) {
            throw new IllegalArgumentException("Matrix must be square.");
        }
    }

    private static void validateRectangular(double[][] matrix) {
        if (matrix == null || matrix.length == 0
                || matrix[0] == null || matrix[0].length == 0) {
            throw new IllegalArgumentException("Matrix cannot be empty.");
        }

        int columns = matrix[0].length;

        for (double[] row : matrix) {
            if (row == null || row.length != columns) {
                throw new IllegalArgumentException(
                        "Matrix must be rectangular."
                );
            }

            for (double value : row) {
                if (!Double.isFinite(value)) {
                    throw new IllegalArgumentException(
                            "Matrix values must be finite."
                    );
                }
            }
        }
    }

    private static double[][] identity(int n) {
        double[][] result = new double[n][n];

        for (int i = 0; i < n; i++) {
            result[i][i] = 1.0;
        }

        return result;
    }

    private static double[][] copy(double[][] matrix) {
        double[][] result = new double[matrix.length][];

        for (int i = 0; i < matrix.length; i++) {
            result[i] = matrix[i].clone();
        }

        return result;
    }
}
