package com.cryptography.codetrackertest.dependencyinjection.constructor;

public class Main {
    private final Calculator calculator;
    public Main(Calculator calculator){
        this.calculator = calculator;
    }
    public String print() {
        return String.valueOf(calculator.print());
    }

}
