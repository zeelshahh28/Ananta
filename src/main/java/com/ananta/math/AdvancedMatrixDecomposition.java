package com.ananta.math;

/**
 * QR and Singular Value Decomposition for real matrices.
 *
 * QR uses Householder reflections.
 * SVD is computed through the eigendecomposition of A^T A.
 */
public final class AdvancedMatrixDecomposition {

    private static final double EPSILON = 1e-12;

    private AdvancedMatrixDecomposition() {
    }

    public record QR(double[][] q, double[][] r) {
        public QR {
            q = copy(q);
            r = copy(r);
        }

        @Override
        public double[][] q() {
            return copy(q);
        }

        @Override
        public double[][] r() {
            return copy(r);
        }
    }

    public record SVD(double[][] u, double[] singularValues, double[][] v) {
        public SVD {
            u = copy(u);
            singularValues = singularValues.clone();
            v = copy(v);
        }

        @Override
        public double[][] u() {
            return copy(u);
        }

        @Override
        public double[] singularValues() {
            return singularValues.clone();
        }

        @Override
        public double[][] v() {
            return copy(v);
        }
    }

    public static QR qrDecomposition(double[][] matrix) {
        validate(matrix);

        int m = matrix.length;
        int n = matrix[0].length;

        double[][] r = copy(matrix);
        double[][] q = identity(m);

        for (int k = 0; k < Math.min(m, n); k++) {
            double norm = 0.0;

            for (int i = k; i < m; i++) {
                norm = Math.hypot(norm, r[i][k]);
            }

            if (norm < EPSILON) {
                continue;
            }

            double alpha = -Math.copySign(norm, r[k][k]);
            double[] vector = new double[m - k];
            vector[0] = r[k][k] - alpha;

            for (int i = k + 1; i < m; i++) {
                vector[i - k] = r[i][k];
            }

            double vectorNorm = 0.0;
            for (double value : vector) {
                vectorNorm = Math.hypot(vectorNorm, value);
            }

            if (vectorNorm < EPSILON) {
                continue;
            }

            for (int i = 0; i < vector.length; i++) {
                vector[i] /= vectorNorm;
            }

            for (int j = k; j < n; j++) {
                double dot = 0.0;

                for (int i = k; i < m; i++) {
                    dot += vector[i - k] * r[i][j];
                }

                for (int i = k; i < m; i++) {
                    r[i][j] -= 2.0 * vector[i - k] * dot;
                }
            }

            for (int i = 0; i < m; i++) {
                double dot = 0.0;

                for (int j = k; j < m; j++) {
                    dot += q[i][j] * vector[j - k];
                }

                for (int j = k; j < m; j++) {
                    q[i][j] -= 2.0 * dot * vector[j - k];
                }
            }
        }

        return new QR(q, r);
    }

    public static SVD svd(double[][] matrix) {
        validate(matrix);

        int m = matrix.length;
        int n = matrix[0].length;

        double[][] ata = multiply(transpose(matrix), matrix);

        EigenDecomposition eigen = new EigenDecomposition(ata);
        double[] eigenvalues = eigen.getEigenvalues();
        double[][] eigenvectors = eigen.getEigenvectors();

        double[] singularValues = new double[n];
        double[][] v = new double[n][n];

        for (int i = 0; i < n; i++) {
            int source = n - 1 - i;
            singularValues[i] = Math.sqrt(Math.max(0.0, eigenvalues[source]));

            for (int j = 0; j < n; j++) {
                v[j][i] = eigenvectors[j][source];
            }
        }

        double[][] u = new double[m][n];

        for (int column = 0; column < n; column++) {
            if (singularValues[column] > EPSILON) {
                for (int row = 0; row < m; row++) {
                    for (int k = 0; k < n; k++) {
                        u[row][column] += matrix[row][k] * v[k][column];
                    }

                    u[row][column] /= singularValues[column];
                }
            }
        }

        return new SVD(u, singularValues, v);
    }

    private static void validate(double[][] matrix) {
        if (matrix == null || matrix.length == 0
                || matrix[0] == null || matrix[0].length == 0) {
            throw new IllegalArgumentException("Matrix cannot be empty.");
        }

        int columns = matrix[0].length;

        for (double[] row : matrix) {
            if (row == null || row.length != columns) {
                throw new IllegalArgumentException("Matrix must be rectangular.");
            }

            for (double value : row) {
                if (!Double.isFinite(value)) {
                    throw new IllegalArgumentException("Matrix values must be finite.");
                }
            }
        }
    }

    private static double[][] transpose(double[][] matrix) {
        double[][] result = new double[matrix[0].length][matrix.length];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                result[j][i] = matrix[i][j];
            }
        }

        return result;
    }

    private static double[][] multiply(double[][] a, double[][] b) {
        double[][] result = new double[a.length][b[0].length];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b[0].length; j++) {
                for (int k = 0; k < b.length; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }

        return result;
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
