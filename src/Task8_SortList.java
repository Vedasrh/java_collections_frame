import java.util.ArrayList;
import java.util.Collections;

/**
 * TASK-8: Sorting List
 * Sort list using Collections.sort()
 */
public class Task8_SortList {
    public static void main(String[] args) {

        // --- Sort Strings ---
        ArrayList<String> names = new ArrayList<>();
        names.add("Priya");
        names.add("Ajay");
        names.add("Sneha");
        names.add("Ravi");
        names.add("Kiran");

        System.out.println("=== String Sorting ===");
        System.out.println("Before sort: " + names);
        Collections.sort(names);                        // Ascending (A-Z)
        System.out.println("After sort (A-Z): " + names);
        Collections.sort(names, Collections.reverseOrder()); // Descending (Z-A)
        System.out.println("After sort (Z-A): " + names);

        // --- Sort Integers ---
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(45);
        numbers.add(12);
        numbers.add(89);
        numbers.add(3);
        numbers.add(67);

        System.out.println("\n=== Integer Sorting ===");
        System.out.println("Before sort: " + numbers);
        Collections.sort(numbers);
        System.out.println("After sort (asc): " + numbers);
        Collections.sort(numbers, Collections.reverseOrder());
        System.out.println("After sort (desc): " + numbers);

        // --- Min and Max ---
        System.out.println("\n=== Min & Max ===");
        System.out.println("Min value: " + Collections.min(numbers));
        System.out.println("Max value: " + Collections.max(numbers));
    }
}
