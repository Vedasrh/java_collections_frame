import java.util.HashSet;

/**
 * TASK-4: HashSet Implementation
 * Store unique values - duplicates are automatically ignored
 */
public class Task4_SetExample {
    public static void main(String[] args) {

        HashSet<String> skills = new HashSet<>();

        // Adding skills (Java appears twice — duplicate will be ignored)
        skills.add("Java");
        skills.add("Spring");
        skills.add("Java");       // Duplicate - will NOT be added
        skills.add("MySQL");
        skills.add("Spring");     // Duplicate - will NOT be added
        skills.add("Hibernate");
        skills.add("REST API");

        // Print the set (order is not guaranteed in HashSet)
        System.out.println("Unique Skills: " + skills);
        System.out.println("Total unique skills: " + skills.size());

        // Check if an element exists
        System.out.println("\nContains 'Java'? " + skills.contains("Java"));
        System.out.println("Contains 'Python'? " + skills.contains("Python"));

        // Remove an element
        skills.remove("MySQL");
        System.out.println("\nAfter removing 'MySQL': " + skills);

        // Iterate over HashSet
        System.out.println("\n=== Iterating HashSet ===");
        for (String skill : skills) {
            System.out.println("Skill: " + skill);
        }
    }
}
