import java.util.ArrayList;

/**
 * TASK-3: List Operations
 * Perform add, remove, get, size operations on ArrayList
 */
public class Task3_ListOperations {
    public static void main(String[] args) {

        ArrayList<String> employees = new ArrayList<>();

        // --- ADD operation ---
        System.out.println("=== ADD Operation ===");
        employees.add("Ajay");
        employees.add("Ravi");
        employees.add("Priya");
        employees.add("Sneha");
        System.out.println("After adding: " + employees);

        // Add at specific index
        employees.add(1, "Kiran"); // Insert at index 1
        System.out.println("After add at index 1: " + employees);

        // --- SIZE operation ---
        System.out.println("\n=== SIZE Operation ===");
        System.out.println("Total employees: " + employees.size());

        // --- GET operation ---
        System.out.println("\n=== GET Operation ===");
        System.out.println("Employee at index 0: " + employees.get(0));
        System.out.println("Employee at index 2: " + employees.get(2));

        // --- REMOVE operation ---
        System.out.println("\n=== REMOVE Operation ===");
        employees.remove("Sneha");              // Remove by value
        System.out.println("After removing 'Sneha': " + employees);

        employees.remove(0);                   // Remove by index
        System.out.println("After removing index 0: " + employees);

        // --- Final state ---
        System.out.println("\n=== Final List ===");
        System.out.println("Employees: " + employees);
        System.out.println("Size: " + employees.size());

        // --- Contains check ---
        System.out.println("\n=== CONTAINS Check ===");
        System.out.println("Contains 'Ravi'? " + employees.contains("Ravi"));
        System.out.println("Contains 'Ajay'? " + employees.contains("Ajay"));
    }
}
