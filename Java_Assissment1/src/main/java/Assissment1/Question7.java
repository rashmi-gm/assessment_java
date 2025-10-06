package Assissment1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

// Employee class
class Employee1 {
    private int id;
    private String name;
    private double salary;

    public Employee1(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
    }
}

// Main class
public class Question7 {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Rashmi", 50000));
        employees.add(new Employee(102, "Rahul", 60000));
        employees.add(new Employee(103, "Sneha", 45000));
        employees.add(new Employee(104, "Vikram", 70000));

        // Sorting by salary ascending
        Collections.sort(employees, new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                return Double.compare(e1.getSalary(), e2.getSalary());
            }
        });

        System.out.println("Employees sorted by salary (ascending):");
        for (Employee emp : employees) {
            System.out.println(emp);
        }

        // Sorting by salary descending
        Collections.sort(employees, (e1, e2) -> Double.compare(e2.getSalary(), e1.getSalary()));
        System.out.println("\nEmployees sorted by salary (descending):");
        employees.forEach(System.out::println);
    }
}


