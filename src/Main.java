import java.util.*;

public class TrainConsistApp {

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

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

        // ---------------- UC3 ----------------
        System.out.println("\n--- UC3: Unique Bogie IDs ---");

        Set<String> bogieIds = new HashSet<>();
        addBogieId(bogieIds, "B1");
        addBogieId(bogieIds, "B2");
        addBogieId(bogieIds, "B3");
        addBogieId(bogieIds, "B2"); // duplicate

        System.out.println("\nUnique Bogie IDs:");
        printSet(bogieIds);

        // ---------------- UC6 ----------------
        System.out.println("\n--- UC6: Bogie Capacity Mapping ---");

        // Create HashMap (Bogie -> Capacity)
        Map<String, Integer> bogieCapacity = new HashMap<>();

        // Insert values
        bogieCapacity.put("Sleeper", 72);
        bogieCapacity.put("AC Chair", 54);
        bogieCapacity.put("First Class", 24);

        // Iterate using entrySet()
        System.out.println("\nBogie Capacity Details:");
        for (Map.Entry<String, Integer> entry : bogieCapacity.entrySet()) {
            System.out.println("Bogie: " + entry.getKey() +
                    " | Capacity: " + entry.getValue());
        }

        // Fast lookup example
        System.out.println("\nCapacity of Sleeper: " + bogieCapacity.get("Sleeper"));

        // Program continues...
    }

    // ---------------- HELPER METHODS ----------------

    private static void printList(List<String> list) {
        System.out.println("Bogies: " + list);
        System.out.println("Total bogies: " + list.size());
    }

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