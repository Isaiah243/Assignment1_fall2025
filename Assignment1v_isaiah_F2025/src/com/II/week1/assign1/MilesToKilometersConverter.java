package com.II.week1.assign1;

public class MilesToKilometersConverter {

    private static final double CONVERSION_FACTOR = 1.60934;

    public double convert(double miles) {
        return miles * CONVERSION_FACTOR;
    }
}
