package ru.pro;

import ru.pro.algorithm.StreamAlgorithmService;
import ru.pro.algorithm.model.Employee;

import java.util.List;

public class App {

    public static void main(String[] args) {
        StreamAlgorithmService service = new StreamAlgorithmService();

        List<Integer> values1 = List.of(5, 2, 10, 9, 4, 3, 10, 1, 13);
        System.out.println(service.findThirdMax(values1));

        System.out.println(service.findUniqueThirdMax(values1));

        List<Employee> employees1 = List.of(
                new Employee("Артур", 99, "Инженер"),
                new Employee("Михаил", 19, "Менеджер"),
                new Employee("Петр", 31, "Инженер"),
                new Employee("Джон", 2, "Дворник"),
                new Employee("Александр", 41, "Инженер")
        );

        System.out.println(service.findNameEngineers(employees1, "Инженер"));

        System.out.println(service.findAvgAgeEngineers(employees1, "Инженер"));


        List<String> values2 = List.of("кот", "собака", "рыбка", "таракан");
        System.out.println(service.findMaxString(values2));


        String string = "london is the capital london of great britain is london";
        System.out.println(service.mapFromString(string));

        List<String> strings = List.of("london", "is", "the", "capital", "of", "great", "britain");
        service.printSortStrings(strings);

        service.getMaxLengthStrings(strings);

    }
}