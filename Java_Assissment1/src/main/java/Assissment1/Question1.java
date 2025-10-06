package Assissment1;
// Immutable Employee class
final class Employee {
    // private final fields
    private final int id;
    private final String name;
    private final double salary;

    // Constructor to initialize all fields
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;   // Strings are immutable
        this.salary = salary;
    }

    // Only getters - no setters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    // toString for better readability
    @Override
    public String toString() {
        return "Employee { " +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                " }";
    }
}

// Driver class to test immutability
public class Question1 {
    public static void main(String[] args) {
        Employee emp = new Employee(101, "rashmi", 25000);

        System.out.println(emp);
        System.out.println("ID: " + emp.getId());
        System.out.println("Name: " + emp.getName());
        System.out.println("Salary: " + emp.getSalary());
    }
}

