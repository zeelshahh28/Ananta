package com.ananta;

import com.ananta.math.Matrix3;
import com.ananta.math.Vector3;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Matrix3Test {

    private void assertMatrixEquals(Matrix3 expected, Matrix3 actual) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                assertEquals(
                    expected.get(i, j),
                    actual.get(i, j),
                    1e-10
                );
            }
        }
    }

    private Matrix3 sampleMatrix() {
        return new Matrix3(new double[][] {
            {1, 2, 3},
            {0, 1, 4},
            {5, 6, 0}
        });
    }

    @Test
    void testIdentityMatrix() {
        assertMatrixEquals(
            new Matrix3(new double[][] {
                {1, 0, 0},
                {0, 1, 0},
                {0, 0, 1}
            }),
            Matrix3.identity()
        );
    }

    @Test
    void testAddition() {
        assertMatrixEquals(
            new Matrix3(new double[][] {
                {2, 0, 0},
                {0, 2, 0},
                {0, 0, 2}
            }),
            Matrix3.identity().add(Matrix3.identity())
        );
    }

    @Test
    void testSubtraction() {
        assertMatrixEquals(
            new Matrix3(new double[][] {
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
            }),
            Matrix3.identity().subtract(Matrix3.identity())
        );
    }

    @Test
    void testScalarMultiplication() {
        assertMatrixEquals(
            new Matrix3(new double[][] {
                {2, 0, 0},
                {0, 2, 0},
                {0, 0, 2}
            }),
            Matrix3.identity().scale(2)
        );
    }

    @Test
    void testMatrixMultiplication() {
        Matrix3 b = new Matrix3(new double[][] {
            {-2, 1, 0},
            {3, 0, 0},
            {4, 5, 1}
        });

        assertMatrixEquals(
            new Matrix3(new double[][] {
                {16, 16, 3},
                {19, 20, 4},
                {8, 5, 0}
            }),
            sampleMatrix().multiply(b)
        );
    }

    @Test
    void testMatrixVectorMultiplication() {
        Vector3 result = sampleMatrix().multiply(
            new Vector3(1, 2, 3)
        );

        assertEquals(14, result.x(), 1e-10);
        assertEquals(14, result.y(), 1e-10);
        assertEquals(17, result.z(), 1e-10);
    }

    @Test
    void testTranspose() {
        assertMatrixEquals(
            new Matrix3(new double[][] {
                {1, 0, 5},
                {2, 1, 6},
                {3, 4, 0}
            }),
            sampleMatrix().transpose()
        );
    }

    @Test
    void testDeterminant() {
        assertEquals(1.0, sampleMatrix().determinant(), 1e-10);
    }

    @Test
    void testInverse() {
        Matrix3 matrix = sampleMatrix();

        assertMatrixEquals(
            Matrix3.identity(),
            matrix.multiply(matrix.inverse())
        );
    }

    @Test
    void testInverseOfSingularMatrix() {
        Matrix3 singular = new Matrix3(new double[][] {
            {1, 2, 3},
            {2, 4, 6},
            {3, 6, 9}
        });

        assertThrows(
            ArithmeticException.class,
            singular::inverse
        );
    }

    @Test
    void testInvalidMatrixDimensions() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Matrix3(new double[][] {
                {1, 2},
                {3, 4}
            })
        );
    }

    @Test
    void testInputArrayIsCopied() {
        double[][] original = {
            {1, 0, 0},
            {0, 1, 0},
            {0, 0, 1}
        };

        Matrix3 matrix = new Matrix3(original);
        original[0][0] = 99;

        assertEquals(1.0, matrix.get(0, 0), 1e-10);
    }
}
