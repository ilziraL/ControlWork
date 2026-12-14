import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Hotel hotel = new Hotel();

        Room room101 = new Room(101, "Standard", 2, 350_000L, true);
        Room room102 = new Room(102, "Standard", 3, 420_000L, true);
        Room room103 = new Room(103, "Comfort", 2, 550_000L, true);
        Room room201 = new Room(201, "Comfort", 4, 700_000L, false);
        Room room202 = new Room(202, "Suite", 4, 1_200_000L, true);
        Room room301 = new Room(301, "Suite", 6, 1_800_000L, false);

        hotel.add(room101);
        hotel.add(room102);
        hotel.add(room103);
        hotel.add(room201);
        hotel.add(room202);
        hotel.add(room301);

        System.out.println("All rooms:");
        for (Room room : hotel.getAll()) {
            System.out.println("  " + room);
        }

        System.out.println("\nFind room 103:");
        hotel.findByNumber(103).ifPresentOrElse(
                room -> System.out.println("  " + room),
                () -> System.out.println("  Room not found")
        );

        System.out.println("\nFree rooms for 2 guests (cheapest first): "
                + hotel.freeNumbersFor(2));
        System.out.println("Free rooms for 4 guests (cheapest first): "
                + hotel.freeNumbersFor(4));

        System.out.println("\nRooms grouped by type:");
        for (Map.Entry<String, List<Room>> entry : hotel.groupByType().entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("\nRemove room 102: " + hotel.remove(102));
        System.out.println("Remove room 999: " + hotel.remove(999));

        System.out.println("\nAll rooms after removal:");
        for (Room room : hotel.getAll()) {
            System.out.println("  " + room);
        }

        try {
            Room invalidRoom = new Room(0, "Standard", 2, 350_000L, true);
            hotel.add(invalidRoom);
        } catch (IllegalArgumentException e) {
            System.out.println("\nInvalid room: " + e.getMessage());
        }

        try {
            hotel.add(new Room(101, "Standard", 2, 350_000L, true));
        } catch (IllegalArgumentException e) {
            System.out.println("Duplicate room: " + e.getMessage());
        }

        System.out.println("Total rooms in hotel: " + hotel.getAll().size());
    }
}
