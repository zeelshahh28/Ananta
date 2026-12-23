package com.ananta.math;

import java.util.Arrays;

/**
 * Computes eigenvalues and eigenvectors of real symmetric matrices
 * using the Jacobi rotation algorithm.
 */
public final class EigenDecomposition {

    private static final double EPSILON = 1e-12;
    private static final int MAX_ITERATIONS = 100;

    private final double[] eigenvalues;
    private final double[][] eigenvectors;

    public EigenDecomposition(double[][] matrix) {
        validateMatrix(matrix);

        int n = matrix.length;
        double[][] a = copyMatrix(matrix);
        double[][] v = identity(n);

        for (int iteration = 0; iteration < MAX_ITERATIONS * n * n; iteration++) {
            int p = 0;
            int q = 0;
            double max = 0.0;

            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    if (Math.abs(a[i][j]) > max) {
                        max = Math.abs(a[i][j]);
                        p = i;
                        q = j;
                    }
                }
            }

            if (max < EPSILON) {
                break;
            }

            double tau = (a[q][q] - a[p][p]) / (2.0 * a[p][q]);
            double t = Math.copySign(1.0, tau)
                    / (Math.abs(tau) + Math.sqrt(1.0 + tau * tau));

            double c = 1.0 / Math.sqrt(1.0 + t * t);
            double s = t * c;

            double app = a[p][p];
            double aqq = a[q][q];
            double apq = a[p][q];

            a[p][p] = app - t * apq;
            a[q][q] = aqq + t * apq;
            a[p][q] = 0.0;
            a[q][p] = 0.0;

            for (int k = 0; k < n; k++) {
                if (k != p && k != q) {
                    double akp = a[k][p];
                    double akq = a[k][q];

                    a[k][p] = c * akp - s * akq;
                    a[p][k] = a[k][p];

                    a[k][q] = s * akp + c * akq;
                    a[q][k] = a[k][q];
                }

                double vkp = v[k][p];
                double vkq = v[k][q];

                v[k][p] = c * vkp - s * vkq;
                v[k][q] = s * vkp + c * vkq;
            }
        }

        eigenvalues = new double[n];

        for (int i = 0; i < n; i++) {
            eigenvalues[i] = a[i][i];
        }

        sortEigenpairs(eigenvalues, v);
        eigenvectors = v;
    }

    private static void validateMatrix(double[][] matrix) {
        if (matrix == null || matrix.length == 0) {
            throw new IllegalArgumentException("Matrix cannot be null or empty.");
        }

        int n = matrix.length;

        for (double[] row : matrix) {
            if (row == null || row.length != n) {
                throw new IllegalArgumentException("Matrix must be square.");
            }

            for (double value : row) {
                if (!Double.isFinite(value)) {
                    throw new IllegalArgumentException("Matrix values must be finite.");
                }
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (Math.abs(matrix[i][j] - matrix[j][i]) > EPSILON) {
                    throw new IllegalArgumentException("Matrix must be symmetric.");
                }
            }
        }
    }

    private static double[][] copyMatrix(double[][] matrix) {
        double[][] copy = new double[matrix.length][];

        for (int i = 0; i < matrix.length; i++) {
            copy[i] = matrix[i].clone();
        }

        return copy;
    }

    private static double[][] identity(int n) {
        double[][] result = new double[n][n];

        for (int i = 0; i < n; i++) {
            result[i][i] = 1.0;
        }

        return result;
    }

    private static void sortEigenpairs(double[] values, double[][] vectors) {
        for (int i = 0; i < values.length - 1; i++) {
            for (int j = i + 1; j < values.length; j++) {
                if (values[i] > values[j]) {
                    double temp = values[i];
                    values[i] = values[j];
                    values[j] = temp;

                    for (int k = 0; k < vectors.length; k++) {
                        double tempVector = vectors[k][i];
                        vectors[k][i] = vectors[k][j];
                        vectors[k][j] = tempVector;
                    }
                }
            }
        }
    }

    public double[] getEigenvalues() {
        return eigenvalues.clone();
    }

    public double[][] getEigenvectors() {
        return copyMatrix(eigenvectors);
    }

    @Override
    public String toString() {
        return "Eigenvalues: " + Arrays.toString(eigenvalues);
    }
}
