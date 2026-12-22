package com.ananta;

import com.ananta.math.Quaternion;
import com.ananta.math.Vector3;
import com.ananta.math.Matrix3;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuaternionTest {

    private static final double TOL = 1e-10;

    private void assertQuaternionEquals(
        Quaternion expected,
        Quaternion actual
    ) {
        assertEquals(expected.w(), actual.w(), TOL);
        assertEquals(expected.x(), actual.x(), TOL);
        assertEquals(expected.y(), actual.y(), TOL);
        assertEquals(expected.z(), actual.z(), TOL);
    }

    private void assertVectorEquals(
        Vector3 expected,
        Vector3 actual
    ) {
        assertEquals(expected.x(), actual.x(), TOL);
        assertEquals(expected.y(), actual.y(), TOL);
        assertEquals(expected.z(), actual.z(), TOL);
    }

    @Test
    void testAddition() {
        assertQuaternionEquals(
            new Quaternion(5, 5, 5, 5),
            new Quaternion(1, 2, 3, 4)
                .add(new Quaternion(4, 3, 2, 1))
        );
    }

    @Test
    void testSubtraction() {
        assertQuaternionEquals(
            new Quaternion(3, 1, -1, -3),
            new Quaternion(4, 3, 2, 1)
                .subtract(new Quaternion(1, 2, 3, 4))
        );
    }

    @Test
    void testScalarMultiplication() {
        assertQuaternionEquals(
            new Quaternion(2, 4, 6, 8),
            new Quaternion(1, 2, 3, 4).scale(2)
        );
    }

    @Test
    void testHamiltonProduct() {
        assertQuaternionEquals(
            new Quaternion(-60, 12, 30, 24),
            new Quaternion(1, 2, 3, 4)
                .multiply(new Quaternion(5, 6, 7, 8))
        );
    }

    @Test
    void testMagnitude() {
        assertEquals(
            Math.sqrt(30),
            new Quaternion(1, 2, 3, 4).magnitude(),
            TOL
        );
    }

    @Test
    void testNormalization() {
        Quaternion result =
            new Quaternion(2, 0, 0, 0).normalize();

        assertQuaternionEquals(
            new Quaternion(1, 0, 0, 0),
            result
        );
    }

    @Test
    void testNormalizeZeroQuaternion() {
        assertThrows(
            ArithmeticException.class,
            () -> new Quaternion(0, 0, 0, 0).normalize()
        );
    }

    @Test
    void testConjugate() {
        assertQuaternionEquals(
            new Quaternion(1, -2, -3, -4),
            new Quaternion(1, 2, 3, 4).conjugate()
        );
    }

    @Test
    void testInverse() {
        Quaternion q = new Quaternion(1, 2, 3, 4);

        Quaternion identity = q.multiply(q.inverse());

        assertQuaternionEquals(
            new Quaternion(1, 0, 0, 0),
            identity
        );
    }

    @Test
    void testInverseOfZeroQuaternion() {
        assertThrows(
            ArithmeticException.class,
            () -> new Quaternion(0, 0, 0, 0).inverse()
        );
    }

    @Test
    void testAxisAngleConstruction() {
        Quaternion q = Quaternion.fromAxisAngle(
            new Vector3(0, 0, 1),
            Math.PI
        );

        assertEquals(0, q.w(), TOL);
        assertEquals(0, q.x(), TOL);
        assertEquals(0, q.y(), TOL);
        assertEquals(1, q.z(), TOL);
    }

    @Test
    void testRotationAroundZAxis() {
        Quaternion q = Quaternion.fromAxisAngle(
            new Vector3(0, 0, 1),
            Math.PI / 2
        );

        assertVectorEquals(
            new Vector3(0, 1, 0),
            q.rotate(new Vector3(1, 0, 0))
        );
    }

    @Test
    void testRotationPreservesMagnitude() {
        Vector3 original = new Vector3(3, 4, 5);

        Quaternion q = Quaternion.fromAxisAngle(
            new Vector3(1, 2, 3),
            Math.PI / 3
        );

        assertEquals(
            original.magnitude(),
            q.rotate(original).magnitude(),
            TOL
        );
    }

    @Test
    void testRotationMatrixConversion() {
        Quaternion q = Quaternion.fromAxisAngle(
            new Vector3(0, 0, 1),
            Math.PI / 2
        );

        Matrix3 matrix = q.toRotationMatrix();

        Vector3 result = matrix.multiply(
            new Vector3(1, 0, 0)
        );

        assertVectorEquals(
            new Vector3(0, 1, 0),
            result
        );
    }
}
