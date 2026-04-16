import java.util.*;

public class TrainConsistApp {

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // ---------------- PASSENGER BOGIE CAPACITIES ----------------
        int[] capacities = {72, 54, 120, 24, 90, 60};

        System.out.println("\n--- Original Capacities ---");
        printArray(capacities);

        // ---------------- UC16: BUBBLE SORT ----------------
        System.out.println("\n--- UC16: Sorting using Bubble Sort ---");

        bubbleSort(capacities);

        System.out.println("\n--- Sorted Capacities ---");
        printArray(capacities);

        System.out.println("\nProgram continues safely...");
    }

    // ---------------- BUBBLE SORT IMPLEMENTATION ----------------
    private static void bubbleSort(int[] arr) {

        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {

            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {

                // Compare adjacent elements
                if (arr[j] > arr[j + 1]) {

                    // Swap logic
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swapped = true;
                }
            }

            // Optimization: stop if already sorted
            if (!swapped) {
                break;
            }
        }
    }

    // ---------------- PRINT ARRAY ----------------
    private static void printArray(int[] arr) {

        for (int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
    }
}