package com.ananta.math;

/**
 * Immutable representation of a complex number:
 * z = real + imaginary * i
 */
public record ComplexNumber(double real, double imaginary) {

    public ComplexNumber add(ComplexNumber other) {
        return new ComplexNumber(
                real + other.real,
                imaginary + other.imaginary
        );
    }

    public ComplexNumber subtract(ComplexNumber other) {
        return new ComplexNumber(
                real - other.real,
                imaginary - other.imaginary
        );
    }

    public ComplexNumber multiply(ComplexNumber other) {
        return new ComplexNumber(
                real * other.real - imaginary * other.imaginary,
                real * other.imaginary + imaginary * other.real
        );
    }

    public ComplexNumber divide(ComplexNumber other) {
        double denominator =
                other.real * other.real +
                other.imaginary * other.imaginary;

        if (denominator == 0.0) {
            throw new ArithmeticException("Cannot divide by zero.");
        }

        return new ComplexNumber(
                (real * other.real + imaginary * other.imaginary) / denominator,
                (imaginary * other.real - real * other.imaginary) / denominator
        );
    }

    public ComplexNumber conjugate() {
        return new ComplexNumber(real, -imaginary);
    }

    public double magnitude() {
        return Math.hypot(real, imaginary);
    }

    public double argument() {
        return Math.atan2(imaginary, real);
    }

    public ComplexNumber normalize() {
        double magnitude = magnitude();

        if (magnitude == 0.0) {
            throw new ArithmeticException("Cannot normalize zero.");
        }

        return new ComplexNumber(
                real / magnitude,
                imaginary / magnitude
        );
    }

    public ComplexNumber scale(double scalar) {
        return new ComplexNumber(
                real * scalar,
                imaginary * scalar
        );
    }

    public ComplexNumber exp() {
        double magnitude = Math.exp(real);

        return new ComplexNumber(
                magnitude * Math.cos(imaginary),
                magnitude * Math.sin(imaginary)
        );
    }

    public ComplexNumber squareRoot() {
        double magnitude = magnitude();
        double realPart = Math.sqrt((magnitude + real) / 2.0);
        double imaginaryPart =
                Math.copySign(Math.sqrt((magnitude - real) / 2.0), imaginary);

        return new ComplexNumber(realPart, imaginaryPart);
    }

    public static ComplexNumber fromPolar(double magnitude, double angle) {
        if (magnitude < 0.0) {
            throw new IllegalArgumentException(
                    "Magnitude cannot be negative."
            );
        }

        return new ComplexNumber(
                magnitude * Math.cos(angle),
                magnitude * Math.sin(angle)
        );
    }

    @Override
    public String toString() {
        return real + (imaginary >= 0 ? " + " : " - ")
                + Math.abs(imaginary) + "i";
    }
}
