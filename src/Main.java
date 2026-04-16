import java.util.*;

public class TrainConsistApp {

    // ---------------- CUSTOM EXCEPTION ----------------
    static class InvalidCapacityException extends Exception {
        public InvalidCapacityException(String message) {
            super(message);
        }
    }

    // ---------------- PASSENGER BOGIE CLASS ----------------
    static class PassengerBogie {
        private final String name;
        private final int capacity;

        // Constructor with validation
        public PassengerBogie(String name, int capacity) throws InvalidCapacityException {

            if (capacity <= 0) {
                throw new InvalidCapacityException(
                        "Invalid capacity for bogie '" + name + "': " + capacity
                );
            }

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
            return "PassengerBogie{name='" + name + "', capacity=" + capacity + "}";
        }
    }

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        List<PassengerBogie> train = new ArrayList<>();

        // ---------------- SAFE CREATION ----------------
        try {
            PassengerBogie b1 = new PassengerBogie("Sleeper", 72);
            PassengerBogie b2 = new PassengerBogie("AC Chair", 54);

            train.add(b1);
            train.add(b2);

            System.out.println("\nValid bogies added successfully.");

        } catch (InvalidCapacityException e) {
            System.out.println("Error while adding bogie: " + e.getMessage());
        }

        // ---------------- INVALID CREATION ATTEMPT ----------------
        try {
            PassengerBogie invalid = new PassengerBogie("Faulty Bogie", 0);
            train.add(invalid); // will NOT execute if exception is thrown

        } catch (InvalidCapacityException e) {
            System.out.println("\nException caught!");
            System.out.println(e.getMessage());
        }

        // ---------------- FINAL STATE ----------------
        System.out.println("\n--- Final Train Consist ---");
        for (PassengerBogie b : train) {
            System.out.println(b);
        }

        System.out.println("\nProgram continues safely...");
    }
}