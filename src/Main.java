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

        public String getType() { return type; }
        public double getPrice() { return price; }
        public List<String> getAmenities() { return amenities; }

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

        // Read-only accessors
        public int getAvailability(String type) {
            return availability.getOrDefault(type, 0);
        }

        public Set<String> getRoomTypes() {
            return availability.keySet();
        }
    }

    // ---------------- SEARCH SERVICE (READ-ONLY) ----------------
    static class SearchService {
        public static void searchAvailableRooms(Inventory inventory, Map<String, Room> roomCatalog) {
            System.out.println("\n--- Available Rooms ---");
            for (String type : inventory.getRoomTypes()) {
                int available = inventory.getAvailability(type);
                if (available > 0) { // defensive filter
                    Room room = roomCatalog.get(type);
                    if (room != null) {
                        System.out.println(room);
                        System.out.println("Available: " + available);
                        System.out.println("----------------------");
                    }
                }
            }
        }
    }

    // ---------------- RESERVATION (REQUEST) ----------------
    static class Reservation {
        private final String guestName;
        private final String roomType;
        private final int nights;

        public Reservation(String guestName, String roomType, int nights) {
            this.guestName = guestName;
            this.roomType = roomType;
            this.nights = nights;
        }

        public String getGuestName() { return guestName; }
        public String getRoomType() { return roomType; }
        public int getNights() { return nights; }

        @Override
        public String toString() {
            return "Reservation[Guest=" + guestName +
                    ", RoomType=" + roomType +
                    ", Nights=" + nights + "]";
        }
    }

    // ---------------- BOOKING REQUEST QUEUE ----------------
    static class BookingRequestQueue {
        private final Queue<Reservation> queue = new LinkedList<>();

        // Intake only (no allocation, no inventory mutation)
        public void submitRequest(Reservation reservation) {
            if (reservation == null) {
                System.out.println("Invalid request ignored (null).");
                return;
            }
            queue.offer(reservation); // FIFO enqueue
            System.out.println("Request added to queue: " + reservation);
        }

        // Peek without removing (read-only view)
        public Reservation peekNext() {
            return queue.peek();
        }

        // For display purposes only
        public void displayQueue() {
            System.out.println("\n--- Booking Request Queue (FIFO Order) ---");
            if (queue.isEmpty()) {
                System.out.println("Queue is empty.");
                return;
            }
            int position = 1;
            for (Reservation r : queue) {
                System.out.println(position++ + ". " + r);
            }
        }

        public int size() {
            return queue.size();
        }
    }

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

        System.out.println("=== Hotel Management App ===");

        // ---------- Inventory & Catalog (existing, read-only for this UC) ----------
        Inventory inventory = new Inventory();
        inventory.addRoom("Single", 5);
        inventory.addRoom("Double", 0);
        inventory.addRoom("Suite", 2);

        Map<String, Room> roomCatalog = new HashMap<>();
        roomCatalog.put("Single", new Room("Single", 100.0, Arrays.asList("WiFi", "TV")));
        roomCatalog.put("Double", new Room("Double", 180.0, Arrays.asList("WiFi", "TV", "Mini Bar")));
        roomCatalog.put("Suite", new Room("Suite", 300.0, Arrays.asList("WiFi", "TV", "Mini Bar", "Jacuzzi")));

        // ---------- Guest searches (read-only) ----------
        SearchService.searchAvailableRooms(inventory, roomCatalog);

        // ---------- UC: Booking Request Queue ----------
        BookingRequestQueue requestQueue = new BookingRequestQueue();

        System.out.println("\n--- Submitting Booking Requests (FIFO Intake) ---");

        // Simulated guest requests (arrival order matters)
        requestQueue.submitRequest(new Reservation("Alice", "Single", 2));
        requestQueue.submitRequest(new Reservation("Bob", "Suite", 1));
        requestQueue.submitRequest(new Reservation("Charlie", "Single", 3));
        requestQueue.submitRequest(new Reservation("Diana", "Suite", 2));

        // Display queue in arrival order
        requestQueue.displayQueue();

        // Peek next request (no removal, no allocation)
        System.out.println("\nNext request to process (peek only): " + requestQueue.peekNext());

        // Verify no inventory mutation occurred
        System.out.println("\nInventory remains unchanged (no allocation at intake stage).");
        System.out.println("Single available: " + inventory.getAvailability("Single"));
        System.out.println("Suite available: " + inventory.getAvailability("Suite"));

        // Program continues... (allocation would be a separate UC)
    }
}