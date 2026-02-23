package org.example;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamAPI_projects {
    public static void main(String[] args) {

        List<Employee> employees = EmployeeDataBase.getAllEmployees();

        //for each loop
            /*employees.forEach(System.out::println);
            employees.stream().forEach(employee ->System.out.println(employee.getName()));
            */

        //filter
            /*Map<String, Double> it = employees.stream()
                    .filter(e -> e.getDept().equals("IT")&&e.getSalary()>76000)
                    .collect(Collectors.toMap(Employee::getName, Employee::getSalary));

              employees.stream()
              .filter(e->e.getGender().equals("F")).findFirst().ifPresent(e-> System.out.println(e.getName()));

              employees.stream()
                .filter(e->e.getGender().equals("M")).findAny().orElseThrow(()->new NoSuchElementException("No employee found"));

            //anyMatch allMatch noneMatch
            boolean b = employees.stream().anyMatch(e -> e.getSalary() > 60000);
            System.out.println(b);

             */

        //map
        //distinct
            /*List<String> collect = employees.stream()
                    .map(Employee::getDept)
                    .distinct()
                    .collect(Collectors.toList());
        //flatMap
            List<String> collect1 = employees.stream()
                    .flatMap(e -> e.getProjects().stream().map(p -> p.getName()))
                    .distinct()
                    .collect(Collectors.toList());
            */
        //sorted
        //Comparator.comparing
            /*
            List<Employee> sortedEmp = employees.stream()
                    .sorted(Comparator.comparing(e -> e.getSalary()))
                    .collect(Collectors.toList());

            //limit
            employees.stream()
                    .sorted(Comparator.comparing(Employee::getSalary).reversed())
                    .limit(3)
                    .forEach(e-> System.out.println(e.getName()+" : "+e.getSalary()));

        //reverse sorted
        //Collections.reverseOrder
            employees.stream()
                    .sorted(Collections
                            .reverseOrder(Comparator
                                    .comparing(e->e.getSalary())))
                    .forEach(System.out::println);
            */

        //max min
            /*employees.stream()
                    .max(Comparator.comparingDouble(Employee::getSalary))
                    .ifPresent(employee -> System.out.println("Max salary employee: "+employee.getName()+"->"+employee.getSalary()));

            Optional<Employee> minSalary = employees.stream().min((Comparator.comparingDouble(Employee::getSalary)));
            */
        //groupingBy
            //Map<String, List<Employee>> empGrpByGender = employees.stream().collect(Collectors.groupingBy(Employee::getGender));


        //groupingBy with mapping
            /*
            Map<String, List<String>> genderList = employees.stream()
                    .collect(Collectors
                            .groupingBy(Employee::getGender, Collectors
                                    .mapping(Employee::getName, Collectors
                                            .toList())));


            genderList.forEach((k,v)-> System.out.println(k+" : "+v));
            */

        //nth highest salary
        /*employees.stream()
                .map(Employee::getSalary)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(4)
                .findFirst()
                .ifPresentOrElse(s-> System.out.println(s),() -> System.out.println("no data"));
        */
        /* covered methods

            forEach(Consumer)
            filter(Predicate)
            collect(Collector)
            map(Function)
            distinct()
            flatMap(Function)
            sorted(Comparator both ASC and DESC)
            min() & max()
            GroupBy
            findFirst()
            findAny()
            anyMatch(Predicate)
            allMatch(Predicate)
            noneMatch(Predicate)
            limit(long maxSize)
            skip(long n)
        */

        List<Integer> list = Arrays.asList(2,3,4,5);

        Integer sum = list.stream().reduce(0, (a, b) -> a + b);
        //System.out.println(sum);



    }
}