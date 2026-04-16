import java.util.*;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class TrainConsistApp {

    // ---------------- BOATIE / BOGIE CLASS ----------------
    static class Bogie {
        private final String name;
        private final int capacity;

        public Bogie(String name, int capacity) {
            this.name = name;
            this.capacity = capacity;
        }

        public String getName() {
            return name;
        }

        public int getCapacity() {
            return capacity;
        }

        @Override
        public String toString() {
            return "Bogie{name='" + name + "', capacity=" + capacity + "}";
        }
    }

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // ---------------- BASE DATA ----------------
        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 54));

        System.out.println("\n--- Existing Bogies ---");
        printBogies(bogies);

        // ---------------- UC11: REGEX VALIDATION ----------------
        System.out.println("\n--- UC11: Train ID & Cargo Code Validation ---");

        // Sample inputs (can be replaced with Scanner input later)
        String trainId1 = "TRN-1234";
        String trainId2 = "TRN12A4";

        String cargoCode1 = "PET-AB";
        String cargoCode2 = "PET-abc";

        // Regex patterns
        String trainIdRegex = "TRN-\\d{4}";
        String cargoCodeRegex = "PET-[A-Z]{2}";

        validate("Train ID", trainId1, trainIdRegex);
        validate("Train ID", trainId2, trainIdRegex);

        System.out.println();

        validate("Cargo Code", cargoCode1, cargoCodeRegex);
        validate("Cargo Code", cargoCode2, cargoCodeRegex);

        // Program continues...
    }

    // ---------------- VALIDATION METHOD ----------------
    private static void validate(String type, String input, String regex) {

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);

        if (matcher.matches()) {
            System.out.println(type + " VALID ✔ : " + input);
        } else {
            System.out.println(type + " INVALID ❌ : " + input);
        }
    }

    // ---------------- HELPER METHOD ----------------
    private static void printBogies(List<Bogie> bogies) {
        for (Bogie b : bogies) {
            System.out.println(b);
        }
    }
}