import java.util.*;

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

        // ---------------- UC7 ----------------
        System.out.println("\n--- UC7: Sorting Bogies by Capacity ---");

        List<Bogie> bogies = new ArrayList<>();

        // Add bogies
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 54));
        bogies.add(new Bogie("First Class", 24));
        bogies.add(new Bogie("Luxury", 12));

        System.out.println("\nBefore Sorting:");
        printBogies(bogies);

        // Sort using Comparator (capacity ascending)
        bogies.sort(Comparator.comparingInt(Bogie::getCapacity));

        System.out.println("\nAfter Sorting (by Capacity Ascending):");
        printBogies(bogies);

        // Program continues...
    }

    // ---------------- HELPER METHOD ----------------
    private static void printBogies(List<Bogie> bogies) {
        for (Bogie b : bogies) {
            System.out.println(b);
        }
    }
}