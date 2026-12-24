package com.ananta.math;

/**
 * Direct O(N^2) discrete Fourier transform for complex-valued samples.
 * Forward convention: X[k] = sum_n x[n] exp(-i 2 pi k n/N).
 * Inverse convention includes division by N.
 */
public final class FourierTransform {
    private FourierTransform() { }

    public static ComplexNumber[] forward(ComplexNumber[] samples) {
        validate(samples);
        int n=samples.length;
        ComplexNumber[] result=new ComplexNumber[n];
        for(int k=0;k<n;k++) {
            double real=0,imag=0;
            for(int t=0;t<n;t++) {
                double angle=-2.0*Math.PI*k*t/n;
                double c=Math.cos(angle),s=Math.sin(angle);
                ComplexNumber x=samples[t];
                real += x.real()*c-x.imaginary()*s;
                imag += x.real()*s+x.imaginary()*c;
            }
            result[k]=new ComplexNumber(real,imag);
        }
        return result;
    }

    public static ComplexNumber[] inverse(ComplexNumber[] spectrum) {
        validate(spectrum);
        int n=spectrum.length;
        ComplexNumber[] result=new ComplexNumber[n];
        for(int t=0;t<n;t++) {
            double real=0,imag=0;
            for(int k=0;k<n;k++) {
                double angle=2.0*Math.PI*k*t/n;
                double c=Math.cos(angle),s=Math.sin(angle);
                ComplexNumber x=spectrum[k];
                real += x.real()*c-x.imaginary()*s;
                imag += x.real()*s+x.imaginary()*c;
            }
            result[t]=new ComplexNumber(real/n,imag/n);
        }
        return result;
    }

    public static double[] magnitudeSpectrum(ComplexNumber[] spectrum) {
        validate(spectrum);
        double[] result=new double[spectrum.length];
        for(int i=0;i<result.length;i++) result[i]=spectrum[i].magnitude();
        return result;
    }

    private static void validate(ComplexNumber[] values) {
        if(values==null||values.length==0) throw new IllegalArgumentException("Samples cannot be empty.");
        for(ComplexNumber value:values)
            if(value==null) throw new IllegalArgumentException("Samples cannot contain null.");
    }
}
