package com.ananta;

import com.ananta.math.EigenDecomposition;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EigenDecompositionTest {

    private static final double TOLERANCE = 1e-9;

    @Test
    void testDiagonalMatrixEigenvalues() {
        double[][] matrix = {
                {2, 0},
                {0, 3}
        };

        EigenDecomposition result = new EigenDecomposition(matrix);

        assertArrayEquals(new double[]{2, 3},
                result.getEigenvalues(), TOLERANCE);
    }

    @Test
    void testSymmetricMatrixEigenvalues() {
        double[][] matrix = {
                {2, 1},
                {1, 2}
        };

        EigenDecomposition result = new EigenDecomposition(matrix);

        assertArrayEquals(new double[]{1, 3},
                result.getEigenvalues(), TOLERANCE);
    }

    @Test
    void testEigenvectorEquation() {
        double[][] matrix = {
                {2, 1},
                {1, 2}
        };

        EigenDecomposition result = new EigenDecomposition(matrix);

        double[] values = result.getEigenvalues();
        double[][] vectors = result.getEigenvectors();

        for (int column = 0; column < values.length; column++) {
            for (int row = 0; row < matrix.length; row++) {
                double av = 0.0;

                for (int k = 0; k < matrix.length; k++) {
                    av += matrix[row][k] * vectors[k][column];
                }

                assertEquals(values[column] * vectors[row][column],
                        av, TOLERANCE);
            }
        }
    }

    @Test
    void testEigenvectorNormalization() {
        double[][] matrix = {
                {4, 1},
                {1, 4}
        };

        EigenDecomposition result = new EigenDecomposition(matrix);
        double[][] vectors = result.getEigenvectors();

        for (int column = 0; column < vectors.length; column++) {
            double magnitude = 0.0;

            for (int row = 0; row < vectors.length; row++) {
                magnitude += vectors[row][column] * vectors[row][column];
            }

            assertEquals(1.0, Math.sqrt(magnitude), TOLERANCE);
        }
    }

    @Test
    void testEigenvaluesAreSorted() {
        double[][] matrix = {
                {5, 0, 0},
                {0, 1, 0},
                {0, 0, 3}
        };

        EigenDecomposition result = new EigenDecomposition(matrix);

        assertArrayEquals(new double[]{1, 3, 5},
                result.getEigenvalues(), TOLERANCE);
    }

    @Test
    void testIdentityMatrix() {
        double[][] matrix = {
                {1, 0},
                {0, 1}
        };

        EigenDecomposition result = new EigenDecomposition(matrix);

        assertArrayEquals(new double[]{1, 1},
                result.getEigenvalues(), TOLERANCE);
    }

    @Test
    void testSingleElementMatrix() {
        double[][] matrix = {{7}};

        EigenDecomposition result = new EigenDecomposition(matrix);

        assertArrayEquals(new double[]{7},
                result.getEigenvalues(), TOLERANCE);
    }

    @Test
    void testNegativeEigenvalues() {
        double[][] matrix = {
                {-2, 0},
                {0, -5}
        };

        EigenDecomposition result = new EigenDecomposition(matrix);

        assertArrayEquals(new double[]{-5, -2},
                result.getEigenvalues(), TOLERANCE);
    }

    @Test
    void testNullMatrixRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new EigenDecomposition(null));
    }

    @Test
    void testEmptyMatrixRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new EigenDecomposition(new double[0][0]));
    }

    @Test
    void testNonSquareMatrixRejected() {
        double[][] matrix = {
                {1, 2},
                {3}
        };

        assertThrows(IllegalArgumentException.class,
                () -> new EigenDecomposition(matrix));
    }

    @Test
    void testNonSymmetricMatrixRejected() {
        double[][] matrix = {
                {1, 2},
                {3, 4}
        };

        assertThrows(IllegalArgumentException.class,
                () -> new EigenDecomposition(matrix));
    }

    @Test
    void testNonFiniteValuesRejected() {
        double[][] matrix = {
                {1, Double.NaN},
                {Double.NaN, 2}
        };

        assertThrows(IllegalArgumentException.class,
                () -> new EigenDecomposition(matrix));
    }

    @Test
    void testReturnedEigenvaluesAreDefensiveCopy() {
        double[][] matrix = {
                {2, 0},
                {0, 3}
        };

        EigenDecomposition result = new EigenDecomposition(matrix);

        double[] values = result.getEigenvalues();
        values[0] = 999;

        assertEquals(2, result.getEigenvalues()[0], TOLERANCE);
    }

    @Test
    void testReturnedEigenvectorsAreDefensiveCopy() {
        double[][] matrix = {
                {2, 0},
                {0, 3}
        };

        EigenDecomposition result = new EigenDecomposition(matrix);

        double[][] vectors = result.getEigenvectors();
        vectors[0][0] = 999;

        assertNotEquals(999, result.getEigenvectors()[0][0]);
    }
}
