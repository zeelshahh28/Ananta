package com.ananta;

import com.ananta.math.ComplexNumber;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ComplexNumberTest {

    private static final double TOLERANCE = 1e-9;

    @Test
    void testAddition() {
        ComplexNumber a = new ComplexNumber(3, 2);
        ComplexNumber b = new ComplexNumber(1, 4);

        assertEquals(new ComplexNumber(4, 6), a.add(b));
    }

    @Test
    void testSubtraction() {
        ComplexNumber a = new ComplexNumber(5, 7);
        ComplexNumber b = new ComplexNumber(2, 3);

        assertEquals(new ComplexNumber(3, 4), a.subtract(b));
    }

    @Test
    void testMultiplication() {
        ComplexNumber a = new ComplexNumber(2, 3);
        ComplexNumber b = new ComplexNumber(4, 5);

        assertEquals(new ComplexNumber(-7, 22), a.multiply(b));
    }

    @Test
    void testDivision() {
        ComplexNumber a = new ComplexNumber(4, 2);
        ComplexNumber b = new ComplexNumber(1, -1);

        assertEquals(new ComplexNumber(1, 3), a.divide(b));
    }

    @Test
    void testDivisionByZero() {
        ComplexNumber a = new ComplexNumber(2, 3);
        ComplexNumber zero = new ComplexNumber(0, 0);

        assertThrows(ArithmeticException.class, () -> a.divide(zero));
    }

    @Test
    void testConjugate() {
        ComplexNumber number = new ComplexNumber(3, 4);

        assertEquals(new ComplexNumber(3, -4), number.conjugate());
    }

    @Test
    void testMagnitude() {
        ComplexNumber number = new ComplexNumber(3, 4);

        assertEquals(5.0, number.magnitude(), TOLERANCE);
    }

    @Test
    void testArgument() {
        ComplexNumber number = new ComplexNumber(0, 1);

        assertEquals(Math.PI / 2, number.argument(), TOLERANCE);
    }

    @Test
    void testNormalization() {
        ComplexNumber number = new ComplexNumber(3, 4);

        ComplexNumber normalized = number.normalize();

        assertEquals(1.0, normalized.magnitude(), TOLERANCE);
    }

    @Test
    void testNormalizeZero() {
        ComplexNumber zero = new ComplexNumber(0, 0);

        assertThrows(ArithmeticException.class, zero::normalize);
    }

    @Test
    void testScaling() {
        ComplexNumber number = new ComplexNumber(2, 3);

        assertEquals(new ComplexNumber(6, 9), number.scale(3));
    }

    @Test
    void testExponential() {
        ComplexNumber number = new ComplexNumber(0, Math.PI);

        ComplexNumber result = number.exp();

        assertEquals(-1.0, result.real(), TOLERANCE);
        assertEquals(0.0, result.imaginary(), TOLERANCE);
    }

    @Test
    void testSquareRoot() {
        ComplexNumber number = new ComplexNumber(3, 4);

        ComplexNumber result = number.squareRoot();

        assertEquals(2.0, result.real(), TOLERANCE);
        assertEquals(1.0, result.imaginary(), TOLERANCE);
    }

    @Test
    void testSquareRootOfNegativeNumber() {
        ComplexNumber number = new ComplexNumber(-4, 0);

        ComplexNumber result = number.squareRoot();

        assertEquals(0.0, result.real(), TOLERANCE);
        assertEquals(2.0, Math.abs(result.imaginary()), TOLERANCE);
    }

    @Test
    void testFromPolar() {
        ComplexNumber result =
                ComplexNumber.fromPolar(5, Math.PI / 2);

        assertEquals(0.0, result.real(), TOLERANCE);
        assertEquals(5.0, result.imaginary(), TOLERANCE);
    }

    @Test
    void testNegativePolarMagnitudeRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> ComplexNumber.fromPolar(-5, 0));
    }

    @Test
    void testToString() {
        assertEquals("3.0 + 4.0i",
                new ComplexNumber(3, 4).toString());

        assertEquals("3.0 - 4.0i",
                new ComplexNumber(3, -4).toString());
    }
}
