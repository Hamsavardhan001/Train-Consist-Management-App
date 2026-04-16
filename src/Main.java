import java.util.*;

public class TrainConsistApp {

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // ---------------- BOGIE ID LIST (UNSORTED) ----------------
        String[] bogieIds = {
                "B105",
                "B203",
                "B011",
                "B450",
                "B099",
                "B310"
        };

        System.out.println("\n--- Bogie IDs ---");
        System.out.println(Arrays.toString(bogieIds));

        // ---------------- SEARCH KEY ----------------
        String searchKey = "B099";

        System.out.println("\nSearching for Bogie ID: " + searchKey);

        // ---------------- UC18: LINEAR SEARCH ----------------
        boolean found = linearSearch(bogieIds, searchKey);

        // ---------------- RESULT ----------------
        if (found) {
            System.out.println("\nResult: Bogie ID FOUND ✔");
        } else {
            System.out.println("\nResult: Bogie ID NOT FOUND ❌");
        }

        System.out.println("\nProgram continues safely...");
    }

    // ---------------- LINEAR SEARCH METHOD ----------------
    private static boolean linearSearch(String[] arr, String key) {

        for (int i = 0; i < arr.length; i++) {

            System.out.println("Checking index " + i + " → " + arr[i]);

            if (arr[i].equals(key)) {
                System.out.println("Match found at index " + i);
                return true; // early termination
            }
        }

        return false;
    }
}