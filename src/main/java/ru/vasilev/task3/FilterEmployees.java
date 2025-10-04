package ru.vasilev.task3;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class FilterEmployees {
    public static void main(String[] args) {

        List<Employee> employees = generateEmployees();

        System.out.println("Исходный список сотрудников:\n");

        for (Employee employee : employees) {
            System.out.println(employee);
        }

        System.out.println("\nОтфильтрованный возраст больше 30\n");

        List<Employee> result = employees.stream()
                .filter(employee -> employee.getAge() >= 30)
                .toList();

        for (Employee employee : result) {
            System.out.println(employee);
        }
    }

    public static List<Employee> generateEmployees() {
        List<Employee> employees = new ArrayList<>();
        Random random = new Random();

        for (int i = 0; i < 10; i++) {
            employees.add(
                    new Employee(
                            String.valueOf((char) ('A' + i)),
                            18 + random.nextInt(24),
                            String.valueOf((char) ('A' + i)),
                            (i + 1)
                    )
            );
        }

        return employees;
    }
}
