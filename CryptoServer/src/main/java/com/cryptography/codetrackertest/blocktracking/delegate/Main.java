package com.cryptography.codetrackertest.blocktracking.delegate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public String getTheYoungestEmployeeSalary(List<People> peoples) {
        return "youngestAge: " + getTheYoungestEmployeeSalary(peoples, true).get("youngestAge") +
                ", totalSalary: " + getTheYoungestEmployeeSalary(peoples, true).get("totalSalary");
    }
    private Map<String, String> getTheYoungestEmployeeSalary(List<People> peoples, boolean active){
      Map<String, String> result = new HashMap<>();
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
      result.put("youngestAge", String.valueOf(youngest));
        result.put("totalSalary", String.valueOf(totalSalary));
      return result;
    }

}
