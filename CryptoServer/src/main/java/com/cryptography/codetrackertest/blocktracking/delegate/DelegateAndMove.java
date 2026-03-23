package com.cryptography.codetrackertest.blocktracking.delegate;

import java.util.List;

public class DelegateAndMove {
    public String getTheYoungestEmployeeSalary(List<People> peoples) {
        int totalSalary = 0;
        for (People p : peoples) {
            totalSalary += p.getSalary();
        }
        int youngest = peoples.isEmpty() ? Integer.MAX_VALUE : peoples.get(0).getAge();
        for (People p : peoples) {
            if (p.getAge() < youngest) {
                youngest = p.getAge();
            }
        }
        return "youngestAge: " + youngest + ", totalSalary: " + totalSalary;
    }

}
