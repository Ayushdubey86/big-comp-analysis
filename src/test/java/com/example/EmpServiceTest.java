package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

class EmpServiceTest {
  @Test
  void salaryRulesAndDepth() {
    List<Employee> data = List.of(
        new Employee(1, "CEO", null, 200_000),
        new Employee(2, "MgrA", 1, 120_000),
        new Employee(3, "E1", 2, 60_000),
        new Employee(4, "E2", 2, 60_000),
        new Employee(5, "Deep1", 4, 50_000),
        new Employee(6, "Deep2", 5, 50_000),
        new Employee(7, "Deep3", 6, 50_000),
        new Employee(8, "Deep4", 7, 50_000),
        new Employee(9, "Deep5", 8, 50_000)
    );

    EmployeeService svc = new EmployeeService(data);

    assertEquals(2, svc.managersOverpaid().size());
    double diff = svc.managersOverpaid().values().iterator().next();
    assertEquals(20_000.0, diff, 0.01);

    var longOnes = svc.reportingTooLong();
    int extra = longOnes.entrySet().stream()
        .filter(e -> e.getKey().getName().equals("Deep5"))
        .findFirst().get().getValue();
    assertEquals(2, extra);
  }
}
