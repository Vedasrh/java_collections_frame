import java.util.HashMap;
import java.util.Map;

/**
 * TASK-6: Iterate Map
 * Print all key-value pairs using different techniques
 */
public class Task6_IterateMap {
    public static void main(String[] args) {

        HashMap<Integer, String> employeeMap = new HashMap<>();
        employeeMap.put(101, "Ajay");
        employeeMap.put(102, "Ravi");
        employeeMap.put(103, "Priya");
        employeeMap.put(104, "Sneha");
        employeeMap.put(105, "Kiran");

        // Method 1: Using entrySet() — most common approach
        System.out.println("=== Method 1: entrySet() ===");
        for (Map.Entry<Integer, String> entry : employeeMap.entrySet()) {
            System.out.println("ID: " + entry.getKey() + " | Name: " + entry.getValue());
        }

        // Method 2: Using keySet() — iterate keys, then get value
        System.out.println("\n=== Method 2: keySet() ===");
        for (Integer id : employeeMap.keySet()) {
            System.out.println("ID: " + id + " -> " + employeeMap.get(id));
        }

        // Method 3: Using values() — only values
        System.out.println("\n=== Method 3: values() only ===");
        for (String name : employeeMap.values()) {
            System.out.println("Employee: " + name);
        }

        // Method 4: forEach with Lambda (Java 8+)
        System.out.println("\n=== Method 4: Lambda forEach ===");
        employeeMap.forEach((id, name) -> 
            System.out.println("EMP-" + id + " : " + name));
    }
}
