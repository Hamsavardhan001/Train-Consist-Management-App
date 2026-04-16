import java.util.*;

public class TrainConsistApp {

    // ---------------- CUSTOM RUNTIME EXCEPTION ----------------
    static class CargoSafetyException extends RuntimeException {
        public CargoSafetyException(String message) {
            super(message);
        }
    }

    // ---------------- GOODS BOGIE CLASS ----------------
    static class GoodsBogie {
        private final String name;
        private final String shape;   // e.g., CYLINDRICAL, RECTANGULAR
        private String cargo;

        public GoodsBogie(String name, String shape) {
            this.name = name;
            this.shape = shape;
        }

        public String getName() {
            return name;
        }

        public String getShape() {
            return shape;
        }

        public String getCargo() {
            return cargo;
        }

        // Cargo assignment with safety validation
        public void assignCargo(String cargoType) {

            try {
                System.out.println("\nAssigning cargo '" + cargoType + "' to " + name);

                // ---------------- SAFETY RULE ----------------
                if (shape.equalsIgnoreCase("RECTANGULAR")
                        && cargoType.equalsIgnoreCase("PETROLEUM")) {

                    throw new CargoSafetyException(
                            "Unsafe assignment! PETROLEUM cannot be placed in RECTANGULAR bogie: " + name
                    );
                }

                this.cargo = cargoType;
                System.out.println("Cargo assigned successfully ✔");

            } catch (CargoSafetyException e) {
                System.out.println("ERROR ❌: " + e.getMessage());

            } finally {
                System.out.println("Finalizing assignment for bogie: " + name);
            }
        }

        @Override
        public String toString() {
            return "GoodsBogie{name='" + name + "', shape='" + shape + "', cargo='" + cargo + "'}";
        }
    }

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // ---------------- GOODS BOGIES ----------------
        GoodsBogie b1 = new GoodsBogie("G1", "CYLINDRICAL");
        GoodsBogie b2 = new GoodsBogie("G2", "RECTANGULAR");

        List<GoodsBogie> train = new ArrayList<>();
        train.add(b1);
        train.add(b2);

        // ---------------- SAFE ASSIGNMENT ----------------
        b1.assignCargo("PETROLEUM");

        // ---------------- UNSAFE ASSIGNMENT ----------------
        b2.assignCargo("PETROLEUM"); // triggers exception

        // ---------------- FINAL STATE ----------------
        System.out.println("\n--- Final Train State ---");
        for (GoodsBogie b : train) {
            System.out.println(b);
        }

        System.out.println("\nProgram continues safely...");
    }
}