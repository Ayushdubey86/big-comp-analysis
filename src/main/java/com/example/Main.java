package com.example;

import java.util.List;
import java.util.Map;

public class Main {
        public static void main(String[] args) throws Exception {
        String filePath = args.length > 0 ? args[0] : null; 
        List<Employee> employees = FileReader.read(filePath);
        EmployeeService svc = new EmployeeService(employees);

        System.out.println("Managers earning less than they should:");
        for (Map.Entry<Employee, Double> e : svc.managersUnderpaid().entrySet()) {
            System.out.println(e.getKey().getName() + " " + e.getValue());
        }
        System.out.println();

        System.out.println("Managers earning more than they should:");
        for (Map.Entry<Employee, Double> e : svc.managersOverpaid().entrySet()) {
            System.out.println(e.getKey().getName() + " " + e.getValue());
        }
        System.out.println();

        System.out.println("Employees with too long reporting lines:");
        for (Map.Entry<Employee, Integer> e : svc.reportingTooLong().entrySet()) {
            System.out.println(e.getKey().getName() + " " + e.getValue());
        }
    }
}
