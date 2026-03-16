package com.cryptography.codetrackertest.dependencyinjection.staticmethod;

public class OrderService {
    public double calculateDiscount(double price, int customerPoints) {
        if (customerPoints > 1000) {
            return price * 0.2;
        } else if (customerPoints > 500) {
            return price * 0.1;
        }
        return 0;
    }

    public double calculateFinalPrice(double price, int customerPoints) {
        double discount = calculateDiscount(price, customerPoints);
        return price - discount;
    }
}
