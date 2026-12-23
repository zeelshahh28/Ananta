package com.ananta;

import com.ananta.math.AdvancedMatrixDecomposition;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AdvancedMatrixDecompositionTest {

    private static final double TOLERANCE = 1e-8;

    @Test
    void testQRReconstruction() {
        double[][] a = {
                {12, -51},
                {6, 167},
                {-4, 24}
        };

        var result = AdvancedMatrixDecomposition.qrDecomposition(a);
        double[][] q = result.q();
        double[][] r = result.r();

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                double value = 0;
                for (int k = 0; k < a.length; k++) {
                    value += q[i][k] * r[k][j];
                }
                assertEquals(a[i][j], value, TOLERANCE);
            }
        }
    }

    @Test
    void testQROrthogonality() {
        double[][] a = {
                {12, -51},
                {6, 167},
                {-4, 24}
        };

        double[][] q =
                AdvancedMatrixDecomposition.qrDecomposition(a).q();

        for (int i = 0; i < q.length; i++) {
            for (int j = 0; j < q.length; j++) {
                double dot = 0;
                for (int k = 0; k < q.length; k++) {
                    dot += q[k][i] * q[k][j];
                }
                assertEquals(i == j ? 1.0 : 0.0, dot, TOLERANCE);
            }
        }
    }

    @Test
    void testQRUpperTriangularR() {
        double[][] a = {
                {1, 2},
                {3, 4},
                {5, 6}
        };

        double[][] r =
                AdvancedMatrixDecomposition.qrDecomposition(a).r();

        assertEquals(0.0, r[1][0], TOLERANCE);
        assertEquals(0.0, r[2][0], TOLERANCE);
        assertEquals(0.0, r[2][1], TOLERANCE);
    }

    @Test
    void testQRDoesNotModifyInput() {
        double[][] a = {
                {1, 2},
                {3, 4}
        };
        double[][] original = {
                {1, 2},
                {3, 4}
        };

        AdvancedMatrixDecomposition.qrDecomposition(a);

        assertArrayEquals(original[0], a[0]);
        assertArrayEquals(original[1], a[1]);
    }

    @Test
    void testSvdSingularValues() {
        double[][] a = {
                {3, 0},
                {0, 2}
        };

        double[] singularValues =
                AdvancedMatrixDecomposition.svd(a).singularValues();

        assertEquals(3.0, singularValues[0], TOLERANCE);
        assertEquals(2.0, singularValues[1], TOLERANCE);
    }

    @Test
    void testSvdReconstruction() {
        double[][] a = {
                {3, 1},
                {1, 3}
        };

        var result = AdvancedMatrixDecomposition.svd(a);
        double[][] u = result.u();
        double[] s = result.singularValues();
        double[][] v = result.v();

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                double value = 0;
                for (int k = 0; k < s.length; k++) {
                    value += u[i][k] * s[k] * v[j][k];
                }
                assertEquals(a[i][j], value, TOLERANCE);
            }
        }
    }

    @Test
    void testSvdSingularValuesAreSortedDescending() {
        double[][] a = {
                {1, 0},
                {0, 5}
        };

        double[] s =
                AdvancedMatrixDecomposition.svd(a).singularValues();

        assertTrue(s[0] >= s[1]);
    }

    @Test
    void testSvdOrthogonalV() {
        double[][] a = {
                {3, 1},
                {1, 3}
        };

        double[][] v = AdvancedMatrixDecomposition.svd(a).v();

        for (int i = 0; i < v.length; i++) {
            for (int j = 0; j < v.length; j++) {
                double dot = 0;
                for (int k = 0; k < v.length; k++) {
                    dot += v[k][i] * v[k][j];
                }
                assertEquals(i == j ? 1.0 : 0.0, dot, TOLERANCE);
            }
        }
    }

    @Test
    void testSvdOrthogonalUForFullRankSquareMatrix() {
        double[][] a = {
                {3, 1},
                {1, 3}
        };

        double[][] u = AdvancedMatrixDecomposition.svd(a).u();

        for (int i = 0; i < u[0].length; i++) {
            for (int j = 0; j < u[0].length; j++) {
                double dot = 0;
                for (int k = 0; k < u.length; k++) {
                    dot += u[k][i] * u[k][j];
                }
                assertEquals(i == j ? 1.0 : 0.0, dot, TOLERANCE);
            }
        }
    }

    @Test
    void testSvdZeroMatrix() {
        double[][] a = {
                {0, 0},
                {0, 0}
        };

        double[] s =
                AdvancedMatrixDecomposition.svd(a).singularValues();

        assertEquals(0.0, s[0], TOLERANCE);
        assertEquals(0.0, s[1], TOLERANCE);
    }

    @Test
    void testEmptyMatrixRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> AdvancedMatrixDecomposition.qrDecomposition(
                        new double[0][0]));
    }

    @Test
    void testNonRectangularMatrixRejected() {
        double[][] a = {
                {1, 2},
                {3}
        };

        assertThrows(IllegalArgumentException.class,
                () -> AdvancedMatrixDecomposition.svd(a));
    }

    @Test
    void testNonFiniteMatrixRejected() {
        double[][] a = {
                {1, Double.NaN},
                {2, 3}
        };

        assertThrows(IllegalArgumentException.class,
                () -> AdvancedMatrixDecomposition.qrDecomposition(a));
    }
}
