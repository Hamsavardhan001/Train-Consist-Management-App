import java.util.*;
import java.util.stream.*;

public class TrainConsistApp {

    // ---------------- GOODS BOGIE CLASS ----------------
    static class GoodsBogie {
        private final String name;
        private final String cargoType;

        public GoodsBogie(String name, String cargoType) {
            this.name = name;
            this.cargoType = cargoType;
        }

        public String getName() {
            return name;
        }

        public String getCargoType() {
            return cargoType;
        }

        @Override
        public String toString() {
            return "GoodsBogie{name='" + name + "', cargoType='" + cargoType + "'}";
        }
    }

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // ---------------- GOODS BOGIE LIST ----------------
        List<GoodsBogie> goodsBogieList = new ArrayList<>();

        goodsBogieList.add(new GoodsBogie("G1", "PETROLEUM"));
        goodsBogieList.add(new GoodsBogie("G2", "PETROLEUM"));
        goodsBogieList.add(new GoodsBogie("G3", "COAL"));
        goodsBogieList.add(new GoodsBogie("G4", "PETROLEUM"));

        System.out.println("\n--- Goods Bogie List ---");
        printGoods(goodsBogieList);

        // ---------------- UC12: SAFETY VALIDATION ----------------
        System.out.println("\n--- UC12: Safety Compliance Check ---");

        boolean isTrainSafe = goodsBogieList.stream()
                .allMatch(b -> validateBogieRule(b));

        System.out.println("\nIs Train Safety Compliant? " + isTrainSafe);

        // Program continues...
    }

    // ---------------- SAFETY RULE FUNCTION ----------------
    private static boolean validateBogieRule(GoodsBogie bogie) {

        // Rule: Cylindrical-type assumption → only PETROLEUM allowed
        if (bogie.getCargoType().equalsIgnoreCase("CYLINDRICAL")) {
            return false;
        }

        // Business rule: only PETROLEUM allowed for safety demo
        if (!bogie.getCargoType().equalsIgnoreCase("PETROLEUM")) {
            return false;
        }

        return true;
    }

    // ---------------- PRINT METHOD ----------------
    private static void printGoods(List<GoodsBogie> list) {
        for (GoodsBogie b : list) {
            System.out.println(b);
        }
    }
}