package com.cryptography.codetrackertest.dependencyinjection.setter;

public class Main {
    private Calculator calculator;

    public void setCalculator(Calculator calculator) {
        this.calculator = calculator;
    }
    public String print(){
        return calculator.print();
    }
}
