import java.util.*;
import java.util.stream.*;

public class TrainConsistApp {

    // ---------------- BOATIE CLASS ----------------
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
            return name + "(" + capacity + ")";
        }
    }

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // ---------------- DATA SET ----------------
        List<Bogie> bogies = new ArrayList<>();

        for (int i = 1; i <= 100000; i++) {
            bogies.add(new Bogie("B" + i, i % 120));
        }

        // ---------------- LOOP BASED FILTER ----------------
        System.out.println("\n--- Loop-Based Filtering ---");

        long startLoop = System.nanoTime();

        List<Bogie> loopResult = new ArrayList<>();
        for (Bogie b : bogies) {
            if (b.getCapacity() > 60) {
                loopResult.add(b);
            }
        }

        long endLoop = System.nanoTime();

        long loopTime = endLoop - startLoop;

        System.out.println("Loop Result Size: " + loopResult.size());
        System.out.println("Loop Execution Time (ns): " + loopTime);

        // ---------------- STREAM BASED FILTER ----------------
        System.out.println("\n--- Stream-Based Filtering ---");

        long startStream = System.nanoTime();

        List<Bogie> streamResult = bogies.stream()
                .filter(b -> b.getCapacity() > 60)
                .collect(Collectors.toList());

        long endStream = System.nanoTime();

        long streamTime = endStream - startStream;

        System.out.println("Stream Result Size: " + streamResult.size());
        System.out.println("Stream Execution Time (ns): " + streamTime);

        // ---------------- COMPARISON ----------------
        System.out.println("\n--- Performance Comparison ---");

        if (loopTime < streamTime) {
            System.out.println("Loop is faster in this run.");
        } else if (streamTime < loopTime) {
            System.out.println("Stream is faster in this run.");
        } else {
            System.out.println("Both have similar performance.");
        }

        System.out.println("\nProgram continues...");
    }
}