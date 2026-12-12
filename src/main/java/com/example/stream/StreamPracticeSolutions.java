package com.example.stream;

import java.util.*;
        import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * 15 Java Stream practice questions - SOLUTIONS.
 * Try each question yourself first, then compare with the code here.
 *
 * Compile: javac StreamPracticeSolutions.java
 * Run:     java StreamPracticeSolutions
 */
public class StreamPracticeSolutions {

    static class Employee {
        private final int id;
        private final String name;
        private final String dept;
        private final double salary;
        private final String gender;
        private final int age;
        private final int joinYear;

        Employee(int id, String name, String dept, double salary,
                 String gender, int age, int joinYear) {
            this.id = id; this.name = name; this.dept = dept; this.salary = salary;
            this.gender = gender; this.age = age; this.joinYear = joinYear;
        }

        public int getId()        { return id; }
        public String getName()   { return name; }
        public String getDept()   { return dept; }
        public double getSalary() { return salary; }
        public String getGender() { return gender; }
        public int getAge()       { return age; }
        public int getJoinYear()  { return joinYear; }

        @Override
        public String toString() { return name; }
    }

    public static void main(String[] args) {

        List<Employee> emps = Arrays.asList(
                new Employee(1, "Ravi",  "IT",      85000, "Male",   29, 2019),
                new Employee(2, "Priya", "HR",      55000, "Female", 26, 2022),
                new Employee(3, "Arjun", "IT",      95000, "Male",   34, 2016),
                new Employee(4, "Sneha", "Finance", 70000, "Female", 31, 2020),
                new Employee(5, "Kiran", "IT",      95000, "Male",   27, 2021),
                new Employee(6, "Meena", "HR",      60000, "Female", 38, 2015),
                new Employee(7, "Rahul", "Finance", 78000, "Male",   25, 2023)
        );

        // ===================== EMPLOYEE-BASED =====================

        // Q1. Highest-paid employee in each department
        //     maxBy returns Optional<Employee>; collectingAndThen unwraps it
        Map<String, Employee> topPaidByDept = emps.stream()
                .collect(Collectors.groupingBy(Employee::getDept,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)),
                                Optional::get)));
        System.out.println("Q1.  Highest paid per dept: " + topPaidByDept);

        // Q2. Split employees into salary > 75000 and the rest
        //     partitioningBy always gives exactly two keys: true and false
        Map<Boolean, List<Employee>> partitioned = emps.stream()
                .collect(Collectors.partitioningBy(e -> e.getSalary() > 75000));
        System.out.println("Q2.  Salary > 75000: " + partitioned);

        // Q3. Sort by department (A-Z), then by salary (high to low) within a department
        List<String> sorted = emps.stream()
                .sorted(Comparator.comparing(Employee::getDept)
                        .thenComparing(Employee::getSalary, Comparator.reverseOrder()))
                .map(e -> e.getDept() + ":" + e.getName() + ":" + (int) e.getSalary())
                .collect(Collectors.toList());
        System.out.println("Q3.  Sorted by dept, then salary desc: " + sorted);

        // Q4. Names of employees who joined after 2019, sorted alphabetically
        List<String> joinedAfter2019 = emps.stream()
                .filter(e -> e.getJoinYear() > 2019)
                .map(Employee::getName)
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Q4.  Joined after 2019: " + joinedAfter2019);

        // Q5. Count male and female employees
        Map<String, Long> genderCount = emps.stream()
                .collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
        System.out.println("Q5.  Gender count: " + genderCount);

        // Q6. Department with the most employees
        String biggestDept = emps.stream()
                .collect(Collectors.groupingBy(Employee::getDept, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("None");
        System.out.println("Q6.  Department with most employees: " + biggestDept);

        // Q7. Salary statistics: count, total, min, max, average in one pass
        DoubleSummaryStatistics stats = emps.stream()
                .mapToDouble(Employee::getSalary)
                .summaryStatistics();
        System.out.println("Q7.  Count=" + stats.getCount() + ", Total=" + stats.getSum()
                + ", Min=" + stats.getMin() + ", Max=" + stats.getMax()
                + ", Avg=" + String.format("%.2f", stats.getAverage()));

        // Q8. Names of the top 3 earners
        List<String> top3 = emps.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .limit(3)
                .map(Employee::getName)
                .collect(Collectors.toList());
        System.out.println("Q8.  Top 3 earners: " + top3);

        // Q9. All names as one comma-separated string, wrapped in [ ]
        String allNames = emps.stream()
                .map(Employee::getName)
                .collect(Collectors.joining(", ", "[", "]"));
        System.out.println("Q9.  All names: " + allNames);

        // Q10. Map of department -> total salary, keys sorted A-Z (TreeMap)
        //      toMap with a merge function (Double::sum) handles duplicate keys;
        //      without it, toMap throws IllegalStateException on a duplicate key
        Map<String, Double> deptSalaryTotal = emps.stream()
                .collect(Collectors.toMap(Employee::getDept, Employee::getSalary,
                        Double::sum, TreeMap::new));
        System.out.println("Q10. Total salary per dept: " + deptSalaryTotal);

        // Q11. Youngest employee in each department (name only)
        Map<String, String> youngestByDept = emps.stream()
                .collect(Collectors.groupingBy(Employee::getDept,
                        Collectors.collectingAndThen(
                                Collectors.minBy(Comparator.comparingInt(Employee::getAge)),
                                opt -> opt.get().getName())));
        System.out.println("Q11. Youngest per dept: " + youngestByDept);

        // ===================== GENERAL (strings / numbers) =====================

        // Q12. Find the duplicate numbers in a list
        //      Set.add returns false if the element is already present
        List<Integer> nums = Arrays.asList(4, 7, 2, 4, 9, 7, 1, 4);
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = nums.stream()
                .filter(n -> !seen.add(n))
                .collect(Collectors.toSet());
        System.out.println("Q12. Duplicates in " + nums + ": " + duplicates);

        // Q13. Reverse each word of a sentence, keep word order
        String sentence = "Java streams are powerful";
        String reversedWords = Arrays.stream(sentence.split(" "))
                .map(w -> new StringBuilder(w).reverse().toString())
                .collect(Collectors.joining(" "));
        System.out.println("Q13. Reversed words: " + reversedWords);

        // Q14. Flatten a list of lists, remove duplicates, sort
        List<List<Integer>> nested = Arrays.asList(
                Arrays.asList(3, 1), Arrays.asList(5, 3, 2), Arrays.asList(1, 4));
        List<Integer> flat = nested.stream()
                .flatMap(List::stream)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Q14. Flattened: " + flat);

        // Q15. Sum of squares of even numbers from 1 to 10
        int sumOfEvenSquares = IntStream.rangeClosed(1, 10)
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .sum();
        System.out.println("Q15. Sum of squares of evens 1-10: " + sumOfEvenSquares);

        // BONUS: check if two strings are anagrams
        String a = "listen", b = "silent";
        boolean isAnagram = sortChars(a).equals(sortChars(b));
        System.out.println("BONUS. \"" + a + "\" and \"" + b + "\" are anagrams: " + isAnagram);
    }

    private static String sortChars(String s) {
        return s.toLowerCase().chars().sorted()
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());
    }
}
