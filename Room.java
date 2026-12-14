public class Room {
    private final int number;
    private final String type;
    private final int capacity;
    private final long pricePerNightKopecks;
    private final boolean free;

    public Room(int number, String type, int capacity, long pricePerNightKopecks, boolean free) {
        if (number <= 0) {
            throw new IllegalArgumentException("Room number must be greater than 0: " + number);
        }
        if (type == null || type.isBlank()) {
            throw new IllegalArgumentException("Room type must not be null or blank");
        }
        if (capacity < 1 || capacity > 6) {
            throw new IllegalArgumentException("Room capacity must be between 1 and 6: " + capacity);
        }
        if (pricePerNightKopecks <= 0) {
            throw new IllegalArgumentException(
                    "Price per night must be greater than 0 kopecks: " + pricePerNightKopecks);
        }

        this.number = number;
        this.type = type;
        this.capacity = capacity;
        this.pricePerNightKopecks = pricePerNightKopecks;
        this.free = free;
    }

    public int getNumber() {
        return number;
    }

    public String getType() {
        return type;
    }

    public int getCapacity() {
        return capacity;
    }

    public long getPricePerNightKopecks() {
        return pricePerNightKopecks;
    }

    public boolean isFree() {
        return free;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Room room = (Room) other;
        return number == room.number;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(number);
    }

    @Override
    public String toString() {
        return "Room{" +
                "number=" + number +
                ", type='" + type + '\'' +
                ", capacity=" + capacity +
                ", pricePerNightKopecks=" + pricePerNightKopecks +
                ", free=" + free +
                '}';
    }
}
