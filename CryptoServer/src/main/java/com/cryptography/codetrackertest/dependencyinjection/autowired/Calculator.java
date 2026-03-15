package com.cryptography.codetrackertest.dependencyinjection.autowired;

import org.springframework.stereotype.Component;

@Component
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
