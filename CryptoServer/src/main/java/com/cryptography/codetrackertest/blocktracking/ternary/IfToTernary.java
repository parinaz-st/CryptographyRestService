package com.cryptography.codetrackertest.blocktracking.ternary;

public class IfToTernary {

    public double calculateDiscount(int price){
        double discount = price > 1000 ? 0.1 : 0.05;
        return discount;
    }
}
