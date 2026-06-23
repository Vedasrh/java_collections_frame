import java.util.HashMap;

/**
 * TASK-5: HashMap Implementation
 * Store employee ID and name using key-value pairs
 */
public class Task5_MapExample {
    public static void main(String[] args) {

        // Create HashMap with Integer key (ID) and String value (Name)
        HashMap<Integer, String> employeeMap = new HashMap<>();

        // --- PUT: Add key-value pairs ---
        employeeMap.put(101, "Ajay");
        employeeMap.put(102, "Ravi");
        employeeMap.put(103, "Priya");
        employeeMap.put(104, "Sneha");
        employeeMap.put(105, "Kiran");

        System.out.println("=== Employee Map ===");
        System.out.println(employeeMap);

        // --- GET: Retrieve value by key ---
        System.out.println("\n=== GET by Key ===");
        System.out.println("Employee with ID 101: " + employeeMap.get(101));
        System.out.println("Employee with ID 103: " + employeeMap.get(103));

        // --- containsKey: Check if key exists ---
        System.out.println("\n=== Key Check ===");
        System.out.println("Contains key 102? " + employeeMap.containsKey(102));
        System.out.println("Contains key 999? " + employeeMap.containsKey(999));

        // --- containsValue: Check if value exists ---
        System.out.println("\n=== Value Check ===");
        System.out.println("Contains value 'Ravi'? " + employeeMap.containsValue("Ravi"));

        // --- Update an existing entry ---
        employeeMap.put(101, "Ajay Kumar"); // Overwrites existing key 101
        System.out.println("\nAfter update: ID 101 -> " + employeeMap.get(101));

        // --- REMOVE by key ---
        employeeMap.remove(105);
        System.out.println("\nAfter removing ID 105: " + employeeMap);

        // --- SIZE ---
        System.out.println("\nTotal employees: " + employeeMap.size());
    }
}
