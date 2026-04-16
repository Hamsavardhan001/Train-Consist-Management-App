import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TrainConsistApp {

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

        // Welcome message
        System.out.println("=== Train Consist Management App ===");

        // ---------------- UC1 ----------------
        List<String> trainConsist = new ArrayList<>();
        System.out.println("\nTrain consist initialized.");
        System.out.println("Initial bogie count: " + trainConsist.size());

        // ---------------- UC2 ----------------
        trainConsist.add("Sleeper");
        trainConsist.add("AC Chair");
        trainConsist.add("First Class");

        System.out.println("\nAfter adding bogies:");
        printList(trainConsist);

        trainConsist.remove("AC Chair");

        System.out.println("\nAfter removing 'AC Chair':");
        printList(trainConsist);

        System.out.println("\nDoes 'Sleeper' exist? " + trainConsist.contains("Sleeper"));

        System.out.println("\nFinal train consist:");
        printList(trainConsist);

        // ---------------- UC3 ----------------
        System.out.println("\n--- UC3: Unique Bogie IDs using HashSet ---");

        Set<String> bogieIds = new HashSet<>();

        // Adding bogie IDs (including duplicates)
        addBogieId(bogieIds, "B1");
        addBogieId(bogieIds, "B2");
        addBogieId(bogieIds, "B3");
        addBogieId(bogieIds, "B2"); // duplicate
        addBogieId(bogieIds, "B1"); // duplicate

        // Display unique bogie IDs
        System.out.println("\nUnique Bogie IDs:");
        printSet(bogieIds);

        // Program continues...
    }

    // ---------------- HELPER METHODS ----------------

    // For UC2 (List)
    private static void printList(List<String> list) {
        System.out.println("Bogies: " + list);
        System.out.println("Total bogies: " + list.size());
    }

    // For UC3 (Set)
    private static void addBogieId(Set<String> set, String id) {
        if (set.add(id)) {
            System.out.println("Added Bogie ID: " + id);
        } else {
            System.out.println("Duplicate ignored: " + id);
        }
    }

    private static void printSet(Set<String> set) {
        System.out.println("Bogie IDs: " + set);
        System.out.println("Total unique bogies: " + set.size());
    }
}