import java.util.ArrayList;


/**
 * TASK-10: Mini Assignment — Employee Management System
 * Store, search, remove, and display employees using Collections
 */

// Employee model class
class EmployeeRecord {
    int id;
    String name;
    String department;
    double salary;

    EmployeeRecord(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return String.format("| %-4d | %-12s | %-15s | Rs. %-8.0f |",
                id, name, department, salary);
    }
}

public class Task10_EmployeeManagement {

    // List to store all employees
    static ArrayList<EmployeeRecord> employees = new ArrayList<>();

    // Add an employee to the list
    static void addEmployee(int id, String name, String dept, double salary) {
        employees.add(new EmployeeRecord(id, name, dept, salary));
        System.out.println("✅ Employee added: " + name);
    }

    // Display all employees
    static void displayAll() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        System.out.println("\n+------+--------------+-----------------+------------+");
        System.out.println("| ID   | Name         | Department      | Salary     |");
        System.out.println("+------+--------------+-----------------+------------+");
        for (EmployeeRecord emp : employees) {
            System.out.println(emp);
        }
        System.out.println("+------+--------------+-----------------+------------+");
        System.out.println("Total employees: " + employees.size());
    }

    // Search employee by ID
    static void searchById(int id) {
        System.out.println("\n=== Search Result for ID: " + id + " ===");
        boolean found = false;
        for (EmployeeRecord emp : employees) {
            if (emp.id == id) {
                System.out.println("Found -> ID: " + emp.id + 
                                   " | Name: " + emp.name + 
                                   " | Dept: " + emp.department + 
                                   " | Salary: " + emp.salary);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("❌ Employee with ID " + id + " not found.");
        }
    }

    // Remove employee by ID
    static void removeById(int id) {
        EmployeeRecord toRemove = null;
        for (EmployeeRecord emp : employees) {
            if (emp.id == id) {
                toRemove = emp;
                break;
            }
        }
        if (toRemove != null) {
            employees.remove(toRemove);
            System.out.println("🗑️  Employee with ID " + id + " (" + toRemove.name + ") removed.");
        } else {
            System.out.println("❌ Employee with ID " + id + " not found.");
        }
    }

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║    EMPLOYEE MANAGEMENT SYSTEM        ║");
        System.out.println("╚══════════════════════════════════════╝");

        // --- Add Employees ---
        System.out.println("\n--- Adding Employees ---");
        addEmployee(101, "Ajay",   "Engineering", 55000);
        addEmployee(102, "Ravi",   "Marketing",   48000);
        addEmployee(103, "Priya",  "Engineering", 62000);
        addEmployee(104, "Sneha",  "HR",          45000);
        addEmployee(105, "Kiran",  "Finance",     51000);

        // --- Display All ---
        System.out.println("\n--- All Employees ---");
        displayAll();

        // --- Search by ID ---
        System.out.println("\n--- Search Operations ---");
        searchById(103);
        searchById(999); // Not found case

        // --- Remove Employee ---
        System.out.println("\n--- Remove Operation ---");
        removeById(102);
        removeById(999); // Not found case

        // --- Display after removal ---
        System.out.println("\n--- Employees After Removal ---");
        displayAll();

        System.out.println("\n✅ Employee Management operations completed!");
    }
}
