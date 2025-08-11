package com.example;

public class Greeter {
    private final String name;
    public Greeter(String name) { this.name = name; }
    public String greet() { return "Hello, " + name + " (from Java)"; }
    public static String staticGreet(String name) {
        return "Static hi, " + name + " (from Java)";
    }
}

