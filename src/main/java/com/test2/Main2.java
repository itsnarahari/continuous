package com.test2;// Online Java Compiler (Editor)
// Write and run Java online using this editor.
import com.continuous.practice.Employee;
import com.continuous.practice.EmployeeDatasource;

import java.util.*;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Main2 {
    public static void main(String[] args) {
        System.out.println("Try clicking the Run button.");
//
//        List<Item> items = List.of(
//        new Item("Cake", "FMC", 100.00),
//        new Item("Random", "ABC", 80.00),
//        new Item("Brush", "FMC", 10.00),
//        new Item("Random2", "ABC", 180.00)
//    );
//
//        Map<String,Optional<Item>> map = items.stream().collect(Collectors.groupingBy(Item::category, Collectors.maxBy(Comparator.comparing(Item::price))));
//
//        items.stream().collect(Collectors.groupingBy(Item::category, Collectors.maxBy(Comparator.comparing(Item::price))));
//
//        Map<String,Item> map2 = items
//                .stream()
//                .collect(Collectors.toMap(Item::category, Function.identity(), BinaryOperator.maxBy(Comparator.comparing(Item::price))));
//
//        System.out.println(map2);
//
//
//        int[] arr = {2,3,3,4,4,6,8};
//
//        //remove the duplicates
//        Set<Integer> uniq = new HashSet<>();
//        for (int i = 0; i < arr.length; i++) {
//            uniq.add(arr[i]);
//        }
//
//        System.out.println("uniq "+ uniq);

//
//        employee list
//
//        dept, id, name, salary
//
//        Map<dept, <Map<String, EmployeeDetails>>
//
//
//        {"GREATER_THAN_5000":["Hari", "Babu"],
//            LESS_THAN_5000: ["Kiran",

        List<Employee> employees =  EmployeeDatasource.getEmployees();
                Map<String, Map<String, List<String>>> results = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                Collectors.groupingBy(e->e.getSalary()>5000? "GREATER_THAN_5000":"LESS_THAN_5000",
                Collectors.mapping(Employee::getName, Collectors.toList()))));

        System.out.println(results);

        }
}

record Item(String name, String category, double price){}