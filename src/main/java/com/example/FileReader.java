package com.example;

import java.io.*;
import java.nio.file.*;
import java.util.*;

/** Assumptions: header present; comma-separated; names don’t contain commas. */
public class FileReader {
    public static List<Employee> read(String filePath) throws IOException {
        BufferedReader br = (filePath == null)
            ? new BufferedReader(new InputStreamReader(
                Objects.requireNonNull(FileReader.class.getResourceAsStream("/employees.csv"),
                "employees.csv not found in resources")))
            : Files.newBufferedReader(Paths.get(filePath));

        List<Employee> out = new ArrayList<>();
        String line = br.readLine(); 
        if (line == null) return out;

        while ((line = br.readLine()) != null) {
            if (line.isBlank()) continue;
            String[] p = line.split(",", -1);
            if (p.length < 4) continue;

            int id = Integer.parseInt(p[0].trim());
            String name = p[1].trim();
            String m = p[2].trim();
            Integer managerId = m.isEmpty() ? null : Integer.parseInt(m);
            double salary = Double.parseDouble(p[3].trim());
            out.add(new Employee(id, name, managerId, salary));
        }
        br.close();
        return out;
    }
}
