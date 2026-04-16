import java.util.*;
import java.util.stream.Collectors;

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

        // ---------------- UC7 BASE DATA ----------------
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 54));
        bogies.add(new Bogie("First Class", 24));
        bogies.add(new Bogie("Luxury", 90));
        bogies.add(new Bogie("General", 120));

        System.out.println("\n--- Original Bogie List ---");
        printBogies(bogies);

        // ---------------- UC8: STREAM FILTERING ----------------
        System.out.println("\n--- UC8: Filter Bogies with Capacity > 60 ---");

        List<Bogie> filteredBogies = bogies.stream()
                .filter(b -> b.getCapacity() > 60)
                .collect(Collectors.toList());

        System.out.println("\nFiltered Bogies:");
        printBogies(filteredBogies);

        // Program continues...
    }

    // ---------------- HELPER METHOD ----------------
    private static void printBogies(List<Bogie> bogies) {
        if (bogies.isEmpty()) {
            System.out.println("No bogies found.");
            return;
        }

        for (Bogie b : bogies) {
            System.out.println(b);
        }
    }
}