package com.ananta.math;

import java.util.Arrays;

/**
 * Dense third-order tensor with dimensions (d0,d1,d2).
 * Values are copied on input and output. Indices are zero-based.
 */
public final class Tensor3 {
    private final int d0, d1, d2;
    private final double[] data;

    public Tensor3(int d0, int d1, int d2) {
        if (d0 <= 0 || d1 <= 0 || d2 <= 0)
            throw new IllegalArgumentException("Tensor dimensions must be positive.");
        this.d0 = d0; this.d1 = d1; this.d2 = d2;
        this.data = new double[Math.multiplyExact(Math.multiplyExact(d0, d1), d2)];
    }

    public Tensor3(int d0, int d1, int d2, double[] values) {
        if (d0 <= 0 || d1 <= 0 || d2 <= 0 || values == null
                || values.length != Math.multiplyExact(Math.multiplyExact(d0, d1), d2))
            throw new IllegalArgumentException("Dimensions must match the supplied tensor data.");
        this.d0 = d0; this.d1 = d1; this.d2 = d2;
        this.data = values.clone();
        for (double v : data)
            if (!Double.isFinite(v)) throw new IllegalArgumentException("Tensor values must be finite.");
    }

    public int dimension0() { return d0; }
    public int dimension1() { return d1; }
    public int dimension2() { return d2; }

    public double get(int i, int j, int k) { return data[index(i,j,k)]; }

    public void set(int i, int j, int k, double value) {
        if (!Double.isFinite(value)) throw new IllegalArgumentException("Tensor value must be finite.");
        data[index(i,j,k)] = value;
    }

    public Tensor3 add(Tensor3 other) {
        requireSameShape(other);
        double[] result = new double[data.length];
        for (int i=0;i<data.length;i++) result[i]=data[i]+other.data[i];
        return new Tensor3(d0,d1,d2,result);
    }

    public Tensor3 scale(double scalar) {
        if (!Double.isFinite(scalar)) throw new IllegalArgumentException("Scale must be finite.");
        double[] result = new double[data.length];
        for (int i=0;i<data.length;i++) result[i]=data[i]*scalar;
        return new Tensor3(d0,d1,d2,result);
    }

    public double frobeniusNorm() {
        double norm=0;
        for(double value:data) norm=Math.hypot(norm,value);
        return norm;
    }

    public double[] toArray() { return data.clone(); }

    private int index(int i,int j,int k) {
        if(i<0||i>=d0||j<0||j>=d1||k<0||k>=d2)
            throw new IndexOutOfBoundsException("Tensor index out of range.");
        return (i*d1+j)*d2+k;
    }
    private void requireSameShape(Tensor3 other) {
        if(other==null||d0!=other.d0||d1!=other.d1||d2!=other.d2)
            throw new IllegalArgumentException("Tensor dimensions must match.");
    }

    @Override public String toString() {
        return "Tensor3"+Arrays.toString(new int[]{d0,d1,d2});
    }
}
