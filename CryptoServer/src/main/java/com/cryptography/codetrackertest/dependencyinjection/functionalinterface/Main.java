package com.cryptography.codetrackertest.dependencyinjection.functionalinterface;

import java.util.function.Supplier;

public class Main {
    Supplier<Calculator> supplier = Calculator::new;

    public String print(int a, int b) {
        return String.valueOf(supplier.get().sum(a, b));
    }
    
}
