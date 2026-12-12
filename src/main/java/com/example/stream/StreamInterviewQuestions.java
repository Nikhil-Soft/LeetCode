package com.example.stream;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamInterviewQuestions {

    // ---------- Employee model ----------
    static class Employee {
        private final int id;
        private final String name;
        private final String dept;
        private final double salary;

        Employee(int id, String name, String dept, double salary) {
            this.id = id;
            this.name = name;
            this.dept = dept;
            this.salary = salary;
        }

        public int getId()         { return id; }
        public String getName()    { return name; }
        public String getDept()    { return dept; }
        public double getSalary()  { return salary; }

        @Override
        public String toString() {
            return name + "(" + dept + ", " + salary + ")";
        }
    }

    public static void main(String[] args) {

        List<Employee> emps = Arrays.asList(
                new Employee(1, "Ravi",   "IT",      85000),
                new Employee(2, "Priya",  "HR",      55000),
                new Employee(3, "Arjun",  "IT",      95000),
                new Employee(4, "Sneha",  "Finance", 70000),
                new Employee(5, "Kiran",  "IT",      95000),   // same salary as Arjun
                new Employee(6, "Meena",  "HR",      60000),
                new Employee(7, "Rahul",  "Finance", 78000)
        );

        String str = "programming";

        // 1. Second highest salary
        //    distinct() handles duplicate top salaries (95000 appears twice)
        Optional<Double> secondHighest = emps.stream()
                .map(Employee::getSalary)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();
        System.out.println("1. Second highest salary: "
                + secondHighest.orElse(null));

        // 2. Group employees by department
        Map<String, List<Employee>> byDept = emps.stream()
                .collect(Collectors.groupingBy(Employee::getDept));
        System.out.println("2. Employees by department: " + byDept);

        // 3. Count each character's frequency
        Map<Character, Long> charFrequency = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println("3. Character frequency in \"" + str + "\": " + charFrequency);

        // 4. First non-repeated character
        //    LinkedHashMap keeps insertion order, so "first" is correct
        Optional<Character> firstNonRepeated = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(),
                        LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst();
        System.out.println("4. First non-repeated character in \"" + str + "\": "
                + firstNonRepeated.orElse(null));

        // 5. Average salary per department
        Map<String, Double> avgSalaryByDept = emps.stream()
                .collect(Collectors.groupingBy(Employee::getDept,
                        Collectors.averagingDouble(Employee::getSalary)));
        System.out.println("5. Average salary per department: " + avgSalaryByDept);
    }
}