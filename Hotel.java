import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Hotel {
    private final Map<Integer, Room> rooms = new LinkedHashMap<>();

    public void add(Room room) {
        if (room == null) {
            throw new IllegalArgumentException("Room must not be null");
        }
        int number = room.getNumber();
        if (rooms.containsKey(number)) {
            throw new IllegalArgumentException("Room with number " + number + " already exists");
        }
        rooms.put(number, room);
    }

    public Optional<Room> findByNumber(int number) {
        return Optional.ofNullable(rooms.get(number));
    }

    public boolean remove(int number) {
        return rooms.remove(number) != null;
    }

    public List<Room> getAll() {
        return new ArrayList<>(rooms.values());
    }
}
