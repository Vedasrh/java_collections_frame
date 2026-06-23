import java.util.ArrayList;

/**
 * TASK-1: Introduction to List (ArrayList)
 * Store employee names using ArrayList
 */
public class Task1_ListExample {
    public static void main(String[] args) {

        // Create an ArrayList to store employee names
        ArrayList<String> employeeNames = new ArrayList<>();

        // Add employee names to the list
        employeeNames.add("Ajay");
        employeeNames.add("Ravi");
        employeeNames.add("Priya");
        employeeNames.add("Sneha");
        employeeNames.add("Kiran");

        // Print the entire list
        System.out.println("Employee Names List: " + employeeNames);
        System.out.println("Total Employees: " + employeeNames.size());
    }
}
