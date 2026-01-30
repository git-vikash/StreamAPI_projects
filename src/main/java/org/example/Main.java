package org.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Employee> employees = EmployeeDataBase.getAllEmployees();
        employees.forEach(System.out::println);
        employees.stream().forEach(employee ->System.out.println(employee));

    }
}