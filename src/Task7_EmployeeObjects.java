import java.util.ArrayList;

/**
 * TASK-7: Real-Time Example Using List
 * Store Employee objects in ArrayList and display them
 */

// Custom Employee class
class Employee {
    int id;
    String name;
    String department;
    double salary;

    // Constructor
    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    // toString() for easy printing
    @Override
    public String toString() {
        return "Employee [ID=" + id + ", Name=" + name + 
               ", Dept=" + department + ", Salary=" + salary + "]";
    }
}

public class Task7_EmployeeObjects {
    public static void main(String[] args) {

        // ArrayList to store Employee objects
        ArrayList<Employee> employeeList = new ArrayList<>();

        // Add Employee objects to the list
        employeeList.add(new Employee(101, "Ajay",  "Engineering", 55000));
        employeeList.add(new Employee(102, "Ravi",  "Marketing",   48000));
        employeeList.add(new Employee(103, "Priya", "Engineering", 62000));
        employeeList.add(new Employee(104, "Sneha", "HR",          45000));
        employeeList.add(new Employee(105, "Kiran", "Finance",     51000));

        // Display all employees
        System.out.println("=== All Employees ===");
        for (Employee emp : employeeList) {
            System.out.println(emp);
        }

        // Access specific employee field
        System.out.println("\n=== First Employee Details ===");
        Employee first = employeeList.get(0);
        System.out.println("Name: " + first.name);
        System.out.println("Department: " + first.department);
        System.out.println("Salary: " + first.salary);

        // Count
        System.out.println("\nTotal employees: " + employeeList.size());
    }
}
