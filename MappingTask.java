import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

class Employee {
    private String firstName, lastName;
    private double salary;

    Employee(String fn, String ln, double s) {
        this.firstName = fn;
        this.lastName = ln;
        this.salary = s;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public double getSalary() { return salary; }
}

public class MappingTask {
    public static void main(String[] args) {
        List<Employee> staff = Arrays.asList(
            new Employee("John", "Doe", 55000),
            new Employee("Jane", "Smith", 62000)
        );

        // Task: Single-statement lambda for formatting
        Function<Employee, String> formatCard = e -> 
            "Name: [" + e.getLastName() + ", " + e.getFirstName() + "] - Salary: $" + e.getSalary();

        // Task: Method Reference
        Function<Employee, Double> salaryPicker = Employee::getSalary;

        // Iterating and applying functions
        staff.forEach(emp -> {
            System.out.println(formatCard.apply(emp));
            System.out.println("Numeric Salary: " + salaryPicker.apply(emp));
            System.out.println("-----------------------------------");
        });
    }
}