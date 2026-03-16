package com.cryptography.codetrackertest.dependencyinjection.staticmethod;

public class OrderService {
    public double calculateFinalPrice(double price, int customerPoints) {
        double discount = DiscountUtil.calculateDiscount(price, customerPoints);
        return price - discount;
    }
}
