package com.II.week1.assign1;

public class LitersToGallonsConverter {

    private static final double CONVERSION_FACTOR = 0.264172;

    public double convert(double liters) {
        return liters * CONVERSION_FACTOR;
    }
}
