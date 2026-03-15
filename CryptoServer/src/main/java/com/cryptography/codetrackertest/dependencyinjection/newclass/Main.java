package com.cryptography.codetrackertest.dependencyinjection.newclass;

public class Main {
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
