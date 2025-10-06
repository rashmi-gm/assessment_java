package com.example.a1demo;



    public class Employee {

        private final int id;
        private final String name;
        private final double salary;

        // Constructor
        public Employee(int id, String name, double salary) {
            this.id = id;
            this.name = name;
            this.salary = salary;
        }

        // Getters
        public int getId() { return id; }
        public String getName() { return name; }
        public double getSalary() { return salary;}
    }

