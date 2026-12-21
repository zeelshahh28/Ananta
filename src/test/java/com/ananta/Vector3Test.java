package com.ananta;

import com.ananta.math.Vector3;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Vector3Test {

    private void assertVectorEquals(
        Vector3 expected,
        Vector3 actual
    ) {
        assertEquals(expected.x(), actual.x(), 1e-10);
        assertEquals(expected.y(), actual.y(), 1e-10);
        assertEquals(expected.z(), actual.z(), 1e-10);
    }

    // BASIC OPERATIONS

    @Test
    void testAddition() {
        assertVectorEquals(
            new Vector3(5, 7, 9),
            new Vector3(1, 2, 3).add(new Vector3(4, 5, 6))
        );
    }

    @Test
    void testSubtraction() {
        assertVectorEquals(
            new Vector3(3, 3, 3),
            new Vector3(4, 5, 6).subtract(new Vector3(1, 2, 3))
        );
    }

    @Test
    void testScalarMultiplication() {
        assertVectorEquals(
            new Vector3(2, 4, 6),
            new Vector3(1, 2, 3).scale(2)
        );
    }

    @Test
    void testScalarDivision() {
        assertVectorEquals(
            new Vector3(3, 4, 5),
            new Vector3(6, 8, 10).divide(2)
        );
    }

    @Test
    void testDivisionByZero() {
        assertThrows(
            ArithmeticException.class,
            () -> new Vector3(1, 2, 3).divide(0)
        );
    }

    @Test
    void testVectorDivisionUnsupported() {
        assertThrows(
            UnsupportedOperationException.class,
            () -> new Vector3(1, 2, 3).divide(
                new Vector3(4, 5, 6)
            )
        );
    }

    // DOT AND CROSS PRODUCTS

    @Test
    void testDotProduct() {
        assertEquals(
            32.0,
            new Vector3(1, 2, 3).dot(new Vector3(4, 5, 6)),
            1e-10
        );
    }

    @Test
    void testCrossProduct() {
        assertVectorEquals(
            new Vector3(0, 0, 1),
            new Vector3(1, 0, 0).cross(new Vector3(0, 1, 0))
        );
    }

    @Test
    void testCrossProductAnticommutativity() {
        Vector3 a = new Vector3(1, 2, 3);
        Vector3 b = new Vector3(4, 5, 6);

        assertVectorEquals(
            a.cross(b).scale(-1),
            b.cross(a)
        );
    }

    @Test
    void testMagnitude() {
        assertEquals(
            5.0,
            new Vector3(3, 4, 0).magnitude(),
            1e-10
        );
    }

    // ADVANCED VECTOR OPERATIONS

    @Test
    void testNormalization() {
        assertVectorEquals(
            new Vector3(0.6, 0.8, 0),
            new Vector3(3, 4, 0).normalize()
        );
    }

    @Test
    void testNormalizeZeroVector() {
        assertThrows(
            ArithmeticException.class,
            () -> new Vector3(0, 0, 0).normalize()
        );
    }

    @Test
    void testAngleBetweenVectors() {
        assertEquals(
            Math.PI / 2,
            new Vector3(1, 0, 0).angleBetween(
                new Vector3(0, 1, 0)
            ),
            1e-10
        );
    }

    @Test
    void testAngleWithZeroVector() {
        assertThrows(
            ArithmeticException.class,
            () -> new Vector3(1, 0, 0).angleBetween(
                new Vector3(0, 0, 0)
            )
        );
    }

    @Test
    void testProjection() {
        assertVectorEquals(
            new Vector3(3, 0, 0),
            new Vector3(3, 4, 0).projectionOnto(
                new Vector3(1, 0, 0)
            )
        );
    }

    @Test
    void testProjectionOntoZeroVector() {
        assertThrows(
            ArithmeticException.class,
            () -> new Vector3(3, 4, 0).projectionOnto(
                new Vector3(0, 0, 0)
            )
        );
    }

    @Test
    void testRejection() {
        assertVectorEquals(
            new Vector3(0, 4, 0),
            new Vector3(3, 4, 0).rejectionFrom(
                new Vector3(1, 0, 0)
            )
        );
    }

    @Test
    void testDistance() {
        assertEquals(
            5.0,
            new Vector3(1, 2, 3).distanceTo(
                new Vector3(4, 6, 3)
            ),
            1e-10
        );
    }

    @Test
    void testLinearInterpolation() {
        assertVectorEquals(
            new Vector3(5, 5, 5),
            new Vector3(0, 0, 0).lerp(
                new Vector3(10, 10, 10), 0.5
            )
        );
    }

    // VECTOR TRIPLE PRODUCT

    @Test
    void testVectorTripleProduct() {
        Vector3 a = new Vector3(1, 0, 0);
        Vector3 b = new Vector3(0, 1, 0);
        Vector3 c = new Vector3(1, 0, 0);

        assertVectorEquals(
            new Vector3(0, 1, 0),
            a.tripleProduct(b, c)
        );
    }

    @Test
    void testVectorTripleProductWithParallelInnerVectors() {
        Vector3 a = new Vector3(1, 2, 3);
        Vector3 b = new Vector3(1, 0, 0);
        Vector3 c = new Vector3(2, 0, 0);

        assertVectorEquals(
            new Vector3(0, 0, 0),
            a.tripleProduct(b, c)
        );
    }

    // SCALAR TRIPLE PRODUCT

    @Test
    void testScalarTripleProduct() {
        Vector3 a = new Vector3(1, 0, 0);
        Vector3 b = new Vector3(0, 1, 0);
        Vector3 c = new Vector3(0, 0, 1);

        assertEquals(
            1.0,
            a.scalarTripleProduct(b, c),
            1e-10
        );
    }

    @Test
    void testScalarTripleProductForCoplanarVectors() {
        Vector3 a = new Vector3(1, 0, 0);
        Vector3 b = new Vector3(0, 1, 0);
        Vector3 c = new Vector3(1, 1, 0);

        assertEquals(
            0.0,
            a.scalarTripleProduct(b, c),
            1e-10
        );
    }
}
