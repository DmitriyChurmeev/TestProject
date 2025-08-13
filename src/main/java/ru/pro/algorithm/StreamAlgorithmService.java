package ru.pro.algorithm;

import ru.pro.algorithm.model.Employee;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamAlgorithmService {

    public int findThirdMax(List<Integer> values) {
        return values.stream()
                .sorted(Comparator.reverseOrder())
                .skip(2)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Not found third max value"));
    }

    public int findUniqueThirdMax(List<Integer> values) {
        return values.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(2)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Not found unique third max value"));
    }

    public List<String> findNameEngineers(List<Employee> employees, String position) {
        return employees.stream()
                .filter(e -> position.equalsIgnoreCase(e.getPosition()))
                .sorted(Comparator.comparingInt(Employee::getAge).reversed())
                .limit(3)
                .map(Employee::getName)
                .collect(Collectors.toList());
    }

    public double findAvgAgeEngineers(List<Employee> employees, String position) {
        return employees.stream()
                .filter(e -> position.equalsIgnoreCase(e.getPosition()))
                .mapToInt(Employee::getAge)
                .average()
                .getAsDouble();
    }

    public String findMaxString(List<String> strings) {
        return strings.stream()
                .max(Comparator.comparingInt(String::length))
                .orElseThrow(() -> new IllegalArgumentException("Not found max string"));
    }

    public Map<String, Long> mapFromString(String strings) {
        return Arrays.stream(strings.split(" "))
                .collect(Collectors.groupingBy(string -> string, Collectors.counting()));
    }

    public void printSortStrings(List<String> strings) {
        strings.stream()
                .sorted(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()))
                .forEach(System.out::println);
    }

    public String getMaxLengthStrings(List<String> strings) {
        return strings.stream()
                .flatMap(string -> Arrays.stream(string.split(" ")))
                .max(Comparator.comparingInt(String::length))
                .orElseThrow(() -> new IllegalArgumentException("Not found max string"));
    }

}
