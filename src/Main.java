import java.util.*;

public class TrainConsistApp {

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // ---------------- TRAIN BOGIE DATA ----------------
        List<String> bogieIds = new ArrayList<>();

        // Uncomment below to test valid scenario
        bogieIds.add("B011");
        bogieIds.add("B099");
        bogieIds.add("B105");

        // ---------------- SEARCH KEY ----------------
        String searchKey = "B099";

        System.out.println("\n--- Bogie List ---");
        System.out.println(bogieIds);

        try {
            System.out.println("\nSearching for: " + searchKey);

            boolean result = searchBogie(bogieIds, searchKey);

            if (result) {
                System.out.println("Result: Bogie FOUND ✔");
            } else {
                System.out.println("Result: Bogie NOT FOUND ❌");
            }

        } catch (IllegalStateException e) {
            System.out.println("ERROR ❌: " + e.getMessage());
        }

        System.out.println("\nProgram continues safely...");
    }

    // ---------------- SEARCH METHOD WITH DEFENSIVE CHECK ----------------
    private static boolean searchBogie(List<String> bogies, String key) {

        // ---------------- UC20: FAIL-FAST CHECK ----------------
        if (bogies == null || bogies.isEmpty()) {
            throw new IllegalStateException(
                    "Search operation failed: No bogies available in the train."
            );
        }

        // ---------------- LINEAR SEARCH LOGIC ----------------
        for (int i = 0; i < bogies.size(); i++) {

            System.out.println("Checking index " + i + " → " + bogies.get(i));

            if (bogies.get(i).equals(key)) {
                System.out.println("Match found at index " + i);
                return true;
            }
        }

        return false;
    }
}