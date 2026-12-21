package com.ananta;

import com.ananta.math.Matrix4;
import com.ananta.math.Vector3;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Matrix4Test {

    private void assertMatrixEquals(Matrix4 expected, Matrix4 actual) {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                assertEquals(expected.get(i, j), actual.get(i, j), 1e-10);
            }
        }
    }

    private Matrix4 sampleMatrix() {
        return new Matrix4(new double[][] {
            {1, 2, 3, 4},
            {0, 1, 4, 2},
            {5, 6, 0, 1},
            {0, 0, 0, 1}
        });
    }

    @Test
    void testIdentity() {
        assertMatrixEquals(Matrix4.identity(), Matrix4.identity());
    }

    @Test
    void testAddition() {
        assertMatrixEquals(
            Matrix4.identity().scale(2),
            Matrix4.identity().add(Matrix4.identity())
        );
    }

    @Test
    void testSubtraction() {
        assertMatrixEquals(
            new Matrix4(new double[][] {
                {0,0,0,0}, {0,0,0,0},
                {0,0,0,0}, {0,0,0,0}
            }),
            Matrix4.identity().subtract(Matrix4.identity())
        );
    }

    @Test
    void testScalarMultiplication() {
        assertMatrixEquals(
            Matrix4.identity().scale(3),
            Matrix4.identity().scale(3)
        );
    }

    @Test
    void testMatrixMultiplication() {
        assertMatrixEquals(
            sampleMatrix(),
            sampleMatrix().multiply(Matrix4.identity())
        );
    }

    @Test
    void testTranspose() {
        assertMatrixEquals(
            new Matrix4(new double[][] {
                {1,0,5,0},
                {2,1,6,0},
                {3,4,0,0},
                {4,2,1,1}
            }),
            sampleMatrix().transpose()
        );
    }

    @Test
    void testDeterminant() {
        assertEquals(
            1.0,
            sampleMatrix().determinant(),
            1e-10
        );
    }

    @Test
    void testInverse() {
        Matrix4 matrix = sampleMatrix();

        assertMatrixEquals(
            Matrix4.identity(),
            matrix.multiply(matrix.inverse())
        );
    }

    @Test
    void testSingularMatrixInverse() {
        Matrix4 singular = new Matrix4(new double[][] {
            {1,2,3,4},
            {2,4,6,8},
            {0,1,2,3},
            {0,0,0,1}
        });

        assertThrows(
            ArithmeticException.class,
            singular::inverse
        );
    }

    @Test
    void testTranslation() {
        Vector3 result = Matrix4.translation(5, 2, 3)
            .transformPoint(new Vector3(1, 1, 1));

        assertEquals(6, result.x(), 1e-10);
        assertEquals(3, result.y(), 1e-10);
        assertEquals(4, result.z(), 1e-10);
    }

    @Test
    void testScaling() {
        Vector3 result = Matrix4.scaling(2, 3, 4)
            .transformPoint(new Vector3(1, 1, 1));

        assertEquals(2, result.x(), 1e-10);
        assertEquals(3, result.y(), 1e-10);
        assertEquals(4, result.z(), 1e-10);
    }

    @Test
    void testRotationZ() {
        Vector3 result = Matrix4.rotationZ(Math.PI / 2)
            .transformPoint(new Vector3(1, 0, 0));

        assertEquals(0, result.x(), 1e-10);
        assertEquals(1, result.y(), 1e-10);
        assertEquals(0, result.z(), 1e-10);
    }

    @Test
    void testDirectionDoesNotTranslate() {
        Vector3 result = Matrix4.translation(5, 2, 3)
            .transformDirection(new Vector3(1, 1, 1));

        assertEquals(1, result.x(), 1e-10);
        assertEquals(1, result.y(), 1e-10);
        assertEquals(1, result.z(), 1e-10);
    }

    @Test
    void testInvalidDimensions() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Matrix4(new double[][] {
                {1,2}, {3,4}
            })
        );
    }
}
