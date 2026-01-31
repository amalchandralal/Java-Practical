package Oops;
import java.util.List;
public class Employee {

    int empId;
    String empName;
    List<String> departments;
    double salary;

    // Constructor
    Employee(int empId, String empName, List<String> departments, double salary) {
        this.empId = empId;
        this.empName = empName;
        this.departments = departments;
        this.salary = salary;
    }

    // Display employee details
    void displayEmployee() {
        System.out.println("Employee ID   : " + empId);
        System.out.println("Employee Name : " + empName);
        System.out.println("Departments   : " + departments);
        System.out.println("Salary        : ₹" + salary);
    }

    // Simple test
    public static void main(String[] args) {
        Employee emp = new Employee(
                101,
                "Amal",
                List.of("IT", "Backend"),
                45000
        );

        emp.displayEmployee();


    }
}
