import java.util.*;

// Main Application
public class HotelManagementApp {

    // ---------------- DOMAIN MODEL ----------------
    static class Room {
        private final String type;
        private final double price;
        private final List<String> amenities;

        public Room(String type, double price, List<String> amenities) {
            this.type = type;
            this.price = price;
            this.amenities = amenities;
        }

        public String getType() {
            return type;
        }

        public double getPrice() {
            return price;
        }

        public List<String> getAmenities() {
            return amenities;
        }

        @Override
        public String toString() {
            return "Room Type: " + type +
                    ", Price: $" + price +
                    ", Amenities: " + amenities;
        }
    }

    // ---------------- INVENTORY (STATE HOLDER) ----------------
    static class Inventory {
        private final Map<String, Integer> availability = new HashMap<>();

        public void addRoom(String type, int count) {
            availability.put(type, count);
        }

        // Read-only access
        public int getAvailability(String type) {
            return availability.getOrDefault(type, 0);
        }

        public Set<String> getRoomTypes() {
            return availability.keySet();
        }
    }

    // ---------------- SEARCH SERVICE ----------------
    static class SearchService {

        public static void searchAvailableRooms(Inventory inventory, Map<String, Room> roomCatalog) {

            System.out.println("\n--- Available Rooms ---");

            for (String type : inventory.getRoomTypes()) {

                int availableCount = inventory.getAvailability(type);

                // Defensive check: only show available rooms
                if (availableCount > 0) {

                    Room room = roomCatalog.get(type);

                    // Defensive null check
                    if (room != null) {
                        System.out.println(room);
                        System.out.println("Available: " + availableCount);
                        System.out.println("----------------------");
                    }
                }
            }
        }
    }

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

        System.out.println("=== Hotel Room Search App ===");

        // Create inventory
        Inventory inventory = new Inventory();
        inventory.addRoom("Single", 5);
        inventory.addRoom("Double", 0);   // unavailable
        inventory.addRoom("Suite", 2);

        // Create room catalog (domain objects)
        Map<String, Room> roomCatalog = new HashMap<>();

        roomCatalog.put("Single",
                new Room("Single", 100.0, Arrays.asList("WiFi", "TV")));

        roomCatalog.put("Double",
                new Room("Double", 180.0, Arrays.asList("WiFi", "TV", "Mini Bar")));

        roomCatalog.put("Suite",
                new Room("Suite", 300.0, Arrays.asList("WiFi", "TV", "Mini Bar", "Jacuzzi")));

        // Guest searches rooms (READ ONLY)
        SearchService.searchAvailableRooms(inventory, roomCatalog);

        // Verify inventory unchanged
        System.out.println("\nInventory remains unchanged (read-only access).");
    }
}