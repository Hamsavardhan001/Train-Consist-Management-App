import java.util.Arrays;

public class TrainConsistApp {

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // ---------------- BOGIE TYPE NAMES ----------------
        String[] bogieTypes = {
                "Sleeper",
                "AC Chair",
                "First Class",
                "General",
                "Luxury",
                "Parcel"
        };

        System.out.println("\n--- Original Bogie Types ---");
        System.out.println(Arrays.toString(bogieTypes));

        // ---------------- UC17: Arrays.sort() ----------------
        System.out.println("\n--- UC17: Sorting Bogie Types Alphabetically ---");

        Arrays.sort(bogieTypes);

        System.out.println("\n--- Sorted Bogie Types ---");
        System.out.println(Arrays.toString(bogieTypes));

        System.out.println("\nProgram continues safely...");
    }
}