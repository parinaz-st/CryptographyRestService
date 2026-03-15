package com.cryptography.codetrackertest.dependencyinjection.staticmethod;

public class Calculator {
    private int a;
    private int b;

    public Calculator(int a, int b) {
        this.a = a;
        this.b = b;
    }
    public int getA() {
        return a;
    }

    public int getB() {
        return b;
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
    public static String printSum(int a, int b){return "Sum:" + String.valueOf( a + b);}

}
