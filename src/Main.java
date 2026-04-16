import java.util.*;

public class TrainConsistApp {

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // ---------------- SORTED BOGIE IDS (PRECONDITION) ----------------
        String[] bogieIds = {
                "B011",
                "B099",
                "B105",
                "B203",
                "B310",
                "B450"
        };

        System.out.println("\n--- Sorted Bogie IDs ---");
        System.out.println(Arrays.toString(bogieIds));

        // ---------------- SEARCH KEY ----------------
        String searchKey = "B310";

        System.out.println("\nSearching for Bogie ID: " + searchKey);

        // ---------------- UC19: BINARY SEARCH ----------------
        boolean found = binarySearch(bogieIds, searchKey);

        // ---------------- RESULT ----------------
        if (found) {
            System.out.println("\nResult: Bogie ID FOUND ✔");
        } else {
            System.out.println("\nResult: Bogie ID NOT FOUND ❌");
        }

        System.out.println("\nProgram continues safely...");
    }

    // ---------------- BINARY SEARCH METHOD ----------------
    private static boolean binarySearch(String[] arr, String key) {

        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            System.out.println("Checking mid index " + mid + " → " + arr[mid]);

            int comparison = key.compareTo(arr[mid]);

            if (comparison == 0) {
                System.out.println("Match found at index " + mid);
                return true;
            }

            if (comparison > 0) {
                low = mid + 1; // search right half
            } else {
                high = mid - 1; // search left half
            }
        }

        return false;
    }
}