package com.example;

public class App {

    public static String sayHello(String name) {
        if (name == null || name.isBlank()) return "Hello, World!";
        return "Hello, " + name + "!";
    }

    public static void main(String[] args) {
        System.out.println(sayHello("Amit"));
    }
}
