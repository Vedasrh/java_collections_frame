import java.util.ArrayList;

/**
 * TASK-2: Iterate List
 * Iterate ArrayList using different types of loops
 */
public class Task2_IterateList {
    public static void main(String[] args) {

        ArrayList<String> employeeNames = new ArrayList<>();
        employeeNames.add("Ajay");
        employeeNames.add("Ravi");
        employeeNames.add("Priya");
        employeeNames.add("Sneha");
        employeeNames.add("Kiran");

        // Method 1: Traditional for loop (with index)
        System.out.println("=== Traditional For Loop ===");
        for (int i = 0; i < employeeNames.size(); i++) {
            System.out.println("Index " + i + " -> " + employeeNames.get(i));
        }

        // Method 2: Enhanced for-each loop
        System.out.println("\n=== Enhanced For-Each Loop ===");
        for (String name : employeeNames) {
            System.out.println("Employee: " + name);
        }

        // Method 3: forEach with Lambda (Java 8+)
        System.out.println("\n=== Lambda forEach ===");
        employeeNames.forEach(name -> System.out.println("Name: " + name));
    }
}
