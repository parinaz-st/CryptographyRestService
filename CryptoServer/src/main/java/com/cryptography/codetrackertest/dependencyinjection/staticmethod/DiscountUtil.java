package com.cryptography.codetrackertest.dependencyinjection.staticmethod;

public class DiscountUtil {
    public static double calculateDiscount(double price, int customerPoints) {
        if (customerPoints > 1000) {
            return price * 0.2;
        } else if (customerPoints > 500) {
            return price * 0.1;
        }
        return 0;
    }

}
