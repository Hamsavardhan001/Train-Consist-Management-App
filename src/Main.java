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

        // ---------------- BASE DATA (UC7/UC8 REUSED) ----------------
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 54));
        bogies.add(new Bogie("First Class", 24));
        bogies.add(new Bogie("Luxury", 90));
        bogies.add(new Bogie("General", 120));
        bogies.add(new Bogie("Sleeper", 80)); // duplicate name category
        bogies.add(new Bogie("AC Chair", 60));

        System.out.println("\n--- Original Bogie List ---");
        printBogies(bogies);

        // ---------------- UC9: GROUPING USING STREAM ----------------
        System.out.println("\n--- UC9: Grouping Bogies by Name ---");

        Map<String, List<Bogie>> groupedBogies = bogies.stream()
                .collect(Collectors.groupingBy(Bogie::getName));

        printGroupedBogies(groupedBogies);

        // Program continues...
    }

    // ---------------- HELPER METHOD: PRINT LIST ----------------
    private static void printBogies(List<Bogie> bogies) {
        for (Bogie b : bogies) {
            System.out.println(b);
        }
    }

    // ---------------- HELPER METHOD: PRINT GROUPED MAP ----------------
    private static void printGroupedBogies(Map<String, List<Bogie>> grouped) {

        for (Map.Entry<String, List<Bogie>> entry : grouped.entrySet()) {

            System.out.println("\nCategory: " + entry.getKey());

            for (Bogie b : entry.getValue()) {
                System.out.println("  " + b);
            }
        }
    }
}