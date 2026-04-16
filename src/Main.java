import java.util.ArrayList;
import java.util.List;

public class TrainConsistApp {

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

        // Welcome message
        System.out.println("=== Train Consist Management App ===");

        // Initialize train consist
        List<String> trainConsist = new ArrayList<>();

        System.out.println("\nTrain consist initialized.");
        System.out.println("Initial bogie count: " + trainConsist.size());

        // ---------------- UC2 OPERATIONS ----------------

        // Add bogies (CREATE)
        trainConsist.add("Sleeper");
        trainConsist.add("AC Chair");
        trainConsist.add("First Class");

        System.out.println("\nAfter adding bogies:");
        printConsist(trainConsist);

        // Remove a bogie (DELETE)
        trainConsist.remove("AC Chair");

        System.out.println("\nAfter removing 'AC Chair':");
        printConsist(trainConsist);

        // Check existence (READ)
        boolean exists = trainConsist.contains("Sleeper");
        System.out.println("\nDoes 'Sleeper' exist? " + exists);

        // Final state
        System.out.println("\nFinal train consist:");
        printConsist(trainConsist);

        // Program continues...
    }

    // ---------------- HELPER METHOD ----------------
    private static void printConsist(List<String> consist) {
        System.out.println("Bogies: " + consist);
        System.out.println("Total bogies: " + consist.size());
    }
}