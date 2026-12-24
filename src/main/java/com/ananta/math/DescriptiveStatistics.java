package com.ananta.math;

import java.util.Arrays;

/** Descriptive statistics for finite, non-empty samples. */
public final class DescriptiveStatistics {
    private final double[] data;
    public DescriptiveStatistics(double... values) {
        if (values == null || values.length == 0) throw new IllegalArgumentException("Sample cannot be empty.");
        data = values.clone();
        for (double x : data) if (!Double.isFinite(x)) throw new IllegalArgumentException("Sample must be finite.");
    }
    public int size() { return data.length; }
    public double mean() {
        double sum = 0, compensation = 0;
        for (double x : data) {
            double y = x - compensation, t = sum + y;
            compensation = (t - sum) - y; sum = t;
        }
        return sum / data.length;
    }
    public double variance() {
        double mean = mean(), sum = 0;
        for (double x : data) { double d=x-mean; sum += d*d; }
        return data.length > 1 ? sum/(data.length-1) : 0.0;
    }
    public double standardDeviation() { return Math.sqrt(variance()); }
    public double median() {
        double[] sorted = data.clone(); Arrays.sort(sorted);
        int mid = sorted.length/2;
        return sorted.length%2==0 ? (sorted[mid-1]+sorted[mid])/2.0 : sorted[mid];
    }
}
