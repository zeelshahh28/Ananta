package com.ananta;

import com.ananta.math.MatrixDecompositions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MatrixDecompositionsTest {

    private static final double TOLERANCE = 1e-9;

    @Test
    void testLUDecomposition() {
        double[][] matrix = {
                {4, 3},
                {6, 3}
        };

        var result = MatrixDecompositions.luDecomposition(matrix);

        double[][] l = result.lower();
        double[][] u = result.upper();
        int[] p = result.permutation();

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                double value = 0;

                for (int k = 0; k < 2; k++) {
                    value += l[i][k] * u[k][j];
                }

                assertEquals(matrix[p[i]][j], value, TOLERANCE);
            }
        }
    }

    @Test
    void testLULowerTriangular() {
        double[][] matrix = {
                {4, 3},
                {6, 3}
        };

        double[][] l = MatrixDecompositions
                .luDecomposition(matrix).lower();

        assertEquals(0.0, l[0][1], TOLERANCE);
        assertEquals(1.0, l[0][0], TOLERANCE);
        assertEquals(1.0, l[1][1], TOLERANCE);
    }

    @Test
    void testLUUpperTriangular() {
        double[][] matrix = {
                {4, 3},
                {6, 3}
        };

        double[][] u = MatrixDecompositions
                .luDecomposition(matrix).upper();

        assertEquals(0.0, u[1][0], TOLERANCE);
    }

    @Test
    void testLURejectsSingularMatrix() {
        double[][] matrix = {
                {1, 2},
                {2, 4}
        };

        assertThrows(ArithmeticException.class,
                () -> MatrixDecompositions.luDecomposition(matrix));
    }

    @Test
    void testCholeskyDecomposition() {
        double[][] matrix = {
                {4, 2},
                {2, 3}
        };

        double[][] l = MatrixDecompositions.choleskyDecomposition(matrix);

        assertEquals(2.0, l[0][0], TOLERANCE);
        assertEquals(1.0, l[1][0], TOLERANCE);
        assertEquals(Math.sqrt(2), l[1][1], TOLERANCE);
    }

    @Test
    void testCholeskyReconstruction() {
        double[][] matrix = {
                {4, 2},
                {2, 3}
        };

        double[][] l = MatrixDecompositions.choleskyDecomposition(matrix);

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                double value = 0;

                for (int k = 0; k < 2; k++) {
                    value += l[i][k] * l[j][k];
                }

                assertEquals(matrix[i][j], value, TOLERANCE);
            }
        }
    }

    @Test
    void testCholeskyRejectsNonPositiveDefiniteMatrix() {
        double[][] matrix = {
                {1, 2},
                {2, 1}
        };

        assertThrows(ArithmeticException.class,
                () -> MatrixDecompositions.choleskyDecomposition(matrix));
    }

    @Test
    void testCholeskyRejectsNonSymmetricMatrix() {
        double[][] matrix = {
                {1, 2},
                {0, 1}
        };

        assertThrows(IllegalArgumentException.class,
                () -> MatrixDecompositions.choleskyDecomposition(matrix));
    }

    @Test
    void testRankOfFullRankMatrix() {
        double[][] matrix = {
                {1, 2},
                {3, 4}
        };

        assertEquals(2, MatrixDecompositions.rank(matrix));
    }

    @Test
    void testRankOfSingularMatrix() {
        double[][] matrix = {
                {1, 2},
                {2, 4}
        };

        assertEquals(1, MatrixDecompositions.rank(matrix));
    }

    @Test
    void testRankOfRectangularMatrix() {
        double[][] matrix = {
                {1, 2, 3},
                {2, 4, 6}
        };

        assertEquals(1, MatrixDecompositions.rank(matrix));
    }

    @Test
    void testRankOfZeroMatrix() {
        double[][] matrix = {
                {0, 0},
                {0, 0}
        };

        assertEquals(0, MatrixDecompositions.rank(matrix));
    }

    @Test
    void testNonSquareMatrixRejectedByLU() {
        double[][] matrix = {
                {1, 2, 3},
                {4, 5, 6}
        };

        assertThrows(IllegalArgumentException.class,
                () -> MatrixDecompositions.luDecomposition(matrix));
    }

    @Test
    void testEmptyMatrixRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> MatrixDecompositions.rank(new double[0][0]));
    }

    @Test
    void testNonFiniteValuesRejected() {
        double[][] matrix = {
                {1, Double.NaN},
                {2, 3}
        };

        assertThrows(IllegalArgumentException.class,
                () -> MatrixDecompositions.rank(matrix));
    }

    @Test
    void testInputMatrixIsNotModified() {
        double[][] matrix = {
                {4, 3},
                {6, 3}
        };

        double[][] original = {
                {4, 3},
                {6, 3}
        };

        MatrixDecompositions.luDecomposition(matrix);

        assertArrayEquals(original[0], matrix[0]);
        assertArrayEquals(original[1], matrix[1]);
    }
}
