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

        // ---------------- BASE DATA ----------------
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 54));
        bogies.add(new Bogie("First Class", 24));
        bogies.add(new Bogie("Luxury", 90));
        bogies.add(new Bogie("General", 120));

        System.out.println("\n--- Bogie List ---");
        printBogies(bogies);

        // ---------------- UC10: TOTAL SEATING CAPACITY ----------------
        System.out.println("\n--- UC10: Total Seating Capacity (Stream Reduce) ---");

        int totalCapacity = bogies.stream()
                .map(Bogie::getCapacity)      // extract capacity
                .reduce(0, Integer::sum);     // aggregate sum

        System.out.println("\nTotal Seating Capacity: " + totalCapacity);

        // Program continues...
    }

    // ---------------- HELPER METHOD ----------------
    private static void printBogies(List<Bogie> bogies) {
        for (Bogie b : bogies) {
            System.out.println(b);
        }
    }
}