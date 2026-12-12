package com.example.stream;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
//import java.util.*;
//import java.util.stream.Collectors;

public class StreamInterview {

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

        public int getId() { return id;}
        public String getName() { return name; }
        public String getDept() { return dept; }
        public double getSalary() { return salary; }


        public String toString() {
            return name + "(" + dept + " , " + salary + ")";
        }

        public static void main(String[] args) {

            List<Employee> emps = Arrays.asList(
                    new Employee(1, "Nikhil", "IT", 1000000),
                    new Employee(2, "Rahul", "IT",2000000),
                    new Employee(3, "Mohit", "Sales", 3000000),
                    new Employee(4, "Abhishek", "IT", 3000000),
                    new Employee(5, "Raju", "Sales", 4000000),
                    new Employee(6, "Kapil", "IT", 5000000),
                    new Employee(7, "Nikhil", "IT", 100000000)
            );

            Optional<Double> secondHighest = emps.stream()
                    .map(Employee::getSalary)
                    .distinct()
                    .sorted(Comparator.reverseOrder())
                    .skip(1)
                    .findFirst();

            System.out.println(secondHighest.orElse(null));

            Map<String, List<Employee>> byDept = emps.stream()
                    .collect(Collectors.groupingBy(Employee::getDept));
            System.out.println(byDept);

            String str = "programming";

            Map<Character, Long> charFrequency = str.chars()
                    .mapToObj(c -> (char) c )
                    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
            System.out.println(str + " = " + charFrequency);

            Optional<Character> firstNonRepeated = str.chars()
                    .mapToObj(c -> ( char) c)
                    .collect(Collectors.groupingBy(Function.identity(),
                            LinkedHashMap::new, Collectors.counting()))
                    .entrySet().stream()
                    .filter(e -> e.getValue() == 1)
                    .map(Map.Entry::getKey)
                    .findFirst();
            System.out.println(str + " = " + firstNonRepeated.orElse(null));

            Map<String, Double> avgSalaryByDept = emps.stream()
                    .collect(Collectors.groupingBy(Employee::getDept,
                            Collectors.averagingDouble(Employee::getSalary)));
            System.out.println(avgSalaryByDept);


        }

    }

}
