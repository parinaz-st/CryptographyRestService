package com.cryptography.codetrackertest.dependencyinjection.functionalinterface;

public class Calculator {
    public Calculator() {
    }

    public int sum(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public String print(int a, int b) {
        return String.valueOf(sum(a, b));
    }

}
