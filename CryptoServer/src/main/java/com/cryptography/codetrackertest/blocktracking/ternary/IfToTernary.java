package com.cryptography.codetrackertest.blocktracking.ternary;

public class IfToTernary {

    public double calculateDiscount(int price){
        double discount = 0.0;
        if(price > 1000){
            discount = 0.1;
        }
        else{
            discount = 0.05;
        }
        return discount;
    }
}
