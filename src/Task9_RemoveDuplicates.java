import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;

/**
 * TASK-9: Remove Duplicates
 * Remove duplicate elements from a list using Set
 */
public class Task9_RemoveDuplicates {
    public static void main(String[] args) {

        // Original list WITH duplicates
        ArrayList<String> listWithDuplicates = new ArrayList<>();
        listWithDuplicates.add("Java");
        listWithDuplicates.add("Spring");
        listWithDuplicates.add("Java");       // duplicate
        listWithDuplicates.add("MySQL");
        listWithDuplicates.add("Spring");     // duplicate
        listWithDuplicates.add("Hibernate");
        listWithDuplicates.add("Java");       // duplicate again
        listWithDuplicates.add("REST API");

        System.out.println("Original list (with duplicates): " + listWithDuplicates);
        System.out.println("Size: " + listWithDuplicates.size());

        // --- Method 1: Using HashSet (order NOT preserved) ---
        HashSet<String> hashSet = new HashSet<>(listWithDuplicates);
        ArrayList<String> uniqueList1 = new ArrayList<>(hashSet);
        System.out.println("\n--- Method 1: HashSet (order may change) ---");
        System.out.println("Unique list: " + uniqueList1);
        System.out.println("Size: " + uniqueList1.size());

        // --- Method 2: Using LinkedHashSet (insertion order preserved) ---
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>(listWithDuplicates);
        ArrayList<String> uniqueList2 = new ArrayList<>(linkedHashSet);
        System.out.println("\n--- Method 2: LinkedHashSet (order preserved) ---");
        System.out.println("Unique list: " + uniqueList2);
        System.out.println("Size: " + uniqueList2.size());

        System.out.println("\nDuplicates removed: " + (listWithDuplicates.size() - uniqueList2.size()));
    }
}
