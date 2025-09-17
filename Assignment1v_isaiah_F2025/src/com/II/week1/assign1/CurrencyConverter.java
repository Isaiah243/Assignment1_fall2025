package com.II.week1.assign1;

public class CurrencyConverter {
 
    private static final double EXCHANGE_RATE = 0.73; 

    public double convertCADtoUSD(double cad) {
        return cad * EXCHANGE_RATE;
    }
}
