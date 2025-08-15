package com.example;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeService {
    private final Map<Integer, Employee> byId;
    private final Map<Integer, List<Employee>> childrenByManager;

    public EmployeeService(List<Employee> employees) {
        this.byId = employees.stream().collect(Collectors.toMap(Employee::getId, e -> e));
        this.childrenByManager = new HashMap<>();
        for (Employee e : employees) {
            if (e.getManagerId() != null) {
                childrenByManager.computeIfAbsent(e.getManagerId(), k -> new ArrayList<>()).add(e);
            }
        }
    }

    /** Managers whose salary is below 20% above avg of direct subs. diff = minAllowed - managerSalary */
    public Map<Employee, Double> managersUnderpaid() {
        Map<Employee, Double> res = new LinkedHashMap<>();
        for (var entry : childrenByManager.entrySet()) {
            Employee mgr = byId.get(entry.getKey());
            double avg = average(entry.getValue());
            double minAllowed = avg * 1.20;
            if (mgr.getSalary() + 1e-9 < minAllowed) {
                res.put(mgr, round2(minAllowed - mgr.getSalary()));
            }
        }
        return res;
    }

    /** Managers whose salary is above 50% over avg of direct subs. diff = managerSalary - maxAllowed */
    public Map<Employee, Double> managersOverpaid() {
        Map<Employee, Double> res = new LinkedHashMap<>();
        for (var entry : childrenByManager.entrySet()) {
            Employee mgr = byId.get(entry.getKey());
            double avg = average(entry.getValue());
            double maxAllowed = avg * 1.50;
            if (mgr.getSalary() - 1e-9 > maxAllowed) {
                res.put(mgr, round2(mgr.getSalary() - maxAllowed));
            }
        }
        return res;
    }

    /** Employees with more than 4 managers between them and CEO. value = how many extra levels (>4). */
    public Map<Employee, Integer> reportingTooLong() {
        Map<Employee, Integer> res = new LinkedHashMap<>();
        Map<Integer, Integer> memoSteps = new HashMap<>();
        for (Employee e : byId.values()) {
            int stepsToTop = stepsToTop(e, memoSteps, new HashSet<>());
            int managersBetween = Math.max(0, stepsToTop - 1);
            if (managersBetween > 4) res.put(e, managersBetween - 4);
        }
        return res;
    }

    // steps from e up to CEO (CEO => 0); guards against broken links/cycles by treating as top (steps=1)
    private int stepsToTop(Employee e, Map<Integer,Integer> memo, Set<Integer> visiting) {
        if (e.getManagerId() == null) return 0;
        if (memo.containsKey(e.getId())) return memo.get(e.getId());
        if (!byId.containsKey(e.getManagerId())) { memo.put(e.getId(), 1); return 1; }
        if (!visiting.add(e.getId())) { memo.put(e.getId(), 1); return 1; }
        int parent = stepsToTop(byId.get(e.getManagerId()), memo, visiting);
        visiting.remove(e.getId());
        int steps = parent + 1;
        memo.put(e.getId(), steps);
        return steps;
    }

    private static double average(List<Employee> subs) {
        if (subs.isEmpty()) return 0.0;
        double sum = 0;
        for (Employee s : subs) sum += s.getSalary();
        return sum / subs.size();
    }
    private static double round2(double v) { return Math.round(v * 100.0) / 100.0; }
}
