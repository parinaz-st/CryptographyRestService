package com.cryptography.codetrackertest.dependencyinjection.newclass;

public class Calculator {
    int a;
    int b;

    int sum() {
        return a + b;
    }

    int subtract() {
        return a - b;
    }

    String print() {
        return String.valueOf(sum());
    }

}
