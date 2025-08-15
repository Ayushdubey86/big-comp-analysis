package com.example;

import java.util.Objects;

public class Employee {
    private final int id;
    private final String name;
    private final Integer managerId;
    private final double salary;

    public Employee(int id, String name, Integer managerId, double salary) {
        this.id = id;
        this.name = name;
        this.managerId = managerId;
        this.salary = salary;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public Integer getManagerId() { return managerId; }
    public double getSalary() { return salary; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Employee)) return false;
        return id == ((Employee) o).id;
    }
    @Override public int hashCode() { return Objects.hash(id); }
    @Override public String toString() { return name + " (id=" + id + ")"; }
}
