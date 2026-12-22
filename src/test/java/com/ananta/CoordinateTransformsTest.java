package com.ananta;

import com.ananta.math.CoordinateTransforms;
import com.ananta.math.CoordinateTransforms.Cylindrical;
import com.ananta.math.CoordinateTransforms.Spherical;
import com.ananta.math.Vector3;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CoordinateTransformsTest {

    private static final double TOLERANCE = 1e-10;

    private void assertVectorEquals(
        Vector3 expected,
        Vector3 actual
    ) {
        assertEquals(expected.x(), actual.x(), TOLERANCE);
        assertEquals(expected.y(), actual.y(), TOLERANCE);
        assertEquals(expected.z(), actual.z(), TOLERANCE);
    }

    // CARTESIAN AND CYLINDRICAL

    @Test
    void testCartesianToCylindrical() {
        Cylindrical result =
            CoordinateTransforms.toCylindrical(
                new Vector3(3, 4, 5)
            );

        assertEquals(5.0, result.r(), TOLERANCE);
        assertEquals(Math.atan2(4, 3), result.theta(), TOLERANCE);
        assertEquals(5.0, result.z(), TOLERANCE);
    }

    @Test
    void testCylindricalToCartesian() {
        Vector3 result =
            CoordinateTransforms.fromCylindrical(
                5, Math.PI / 2, 3
            );

        assertVectorEquals(
            new Vector3(0, 5, 3),
            result
        );
    }

    @Test
    void testCylindricalRoundTrip() {
        Vector3 original = new Vector3(3, 4, 5);

        Cylindrical cylindrical =
            CoordinateTransforms.toCylindrical(original);

        Vector3 result =
            CoordinateTransforms.fromCylindrical(
                cylindrical.r(),
                cylindrical.theta(),
                cylindrical.z()
            );

        assertVectorEquals(original, result);
    }

    @Test
    void testCylindricalAxisConvention() {
        Cylindrical result =
            CoordinateTransforms.toCylindrical(
                new Vector3(0, 0, 5)
            );

        assertEquals(0.0, result.r(), TOLERANCE);
        assertEquals(0.0, result.theta(), TOLERANCE);
        assertEquals(5.0, result.z(), TOLERANCE);
    }

    // CARTESIAN AND SPHERICAL

    @Test
    void testCartesianToSpherical() {
        Spherical result =
            CoordinateTransforms.toSpherical(
                new Vector3(1, 1, 1)
            );

        assertEquals(Math.sqrt(3), result.rho(), TOLERANCE);
        assertEquals(Math.PI / 4, result.theta(), TOLERANCE);
        assertEquals(
            Math.acos(1 / Math.sqrt(3)),
            result.phi(),
            TOLERANCE
        );
    }

    @Test
    void testSphericalToCartesian() {
        Vector3 result =
            CoordinateTransforms.fromSpherical(
                5, 0, Math.PI / 2
            );

        assertVectorEquals(
            new Vector3(5, 0, 0),
            result
        );
    }

    @Test
    void testSphericalRoundTrip() {
        Vector3 original = new Vector3(3, 4, 5);

        Spherical spherical =
            CoordinateTransforms.toSpherical(original);

        Vector3 result =
            CoordinateTransforms.fromSpherical(
                spherical.rho(),
                spherical.theta(),
                spherical.phi()
            );

        assertVectorEquals(original, result);
    }

    @Test
    void testSphericalOriginConvention() {
        Spherical result =
            CoordinateTransforms.toSpherical(
                new Vector3(0, 0, 0)
            );

        assertEquals(0.0, result.rho(), TOLERANCE);
        assertEquals(0.0, result.theta(), TOLERANCE);
        assertEquals(0.0, result.phi(), TOLERANCE);
    }

    // CYLINDRICAL AND SPHERICAL

    @Test
    void testCylindricalToSpherical() {
        Spherical result =
            CoordinateTransforms.cylindricalToSpherical(
                new Cylindrical(3, 0, 4)
            );

        assertEquals(5.0, result.rho(), TOLERANCE);
        assertEquals(0.0, result.theta(), TOLERANCE);
        assertEquals(Math.acos(4.0 / 5.0), result.phi(), TOLERANCE);
    }

    @Test
    void testSphericalToCylindrical() {
        Cylindrical result =
            CoordinateTransforms.sphericalToCylindrical(
                new Spherical(5, 0, Math.PI / 2)
            );

        assertEquals(5.0, result.r(), TOLERANCE);
        assertEquals(0.0, result.theta(), TOLERANCE);
        assertEquals(0.0, result.z(), TOLERANCE);
    }

    // INVALID INPUTS

    @Test
    void testNegativeCylindricalRadius() {
        assertThrows(
            IllegalArgumentException.class,
            () -> CoordinateTransforms.fromCylindrical(
                -2, 0, 1
            )
        );
    }

    @Test
    void testNegativeSphericalRadius() {
        assertThrows(
            IllegalArgumentException.class,
            () -> CoordinateTransforms.fromSpherical(
                -2, 0, Math.PI / 2
            )
        );
    }

    @Test
    void testInvalidPolarAngle() {
        assertThrows(
            IllegalArgumentException.class,
            () -> CoordinateTransforms.fromSpherical(
                2, 0, 2 * Math.PI
            )
        );
    }

    @Test
    void testNonFiniteCoordinate() {
        assertThrows(
            IllegalArgumentException.class,
            () -> CoordinateTransforms.fromCylindrical(
                Double.NaN, 0, 1
            )
        );
    }

    @Test
    void testNullCartesianPoint() {
        assertThrows(
            IllegalArgumentException.class,
            () -> CoordinateTransforms.toSpherical(null)
        );
    }
}
