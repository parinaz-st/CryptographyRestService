package com.cryptography.codetrackertest.dependencyinjection.constructor;

public class Calculator {
    private int a;
    private int b;

    public Calculator(int a, int b) {
        this.a = a;
        this.b = b;
    }
    public int sum() {
        return a + b;
    }

    public int subtract() {
        return a - b;
    }

    public String print() {
        return String.valueOf(sum());
    }

}
