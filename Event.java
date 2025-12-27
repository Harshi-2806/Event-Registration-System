import java.util.ArrayList;
import java.util.List;

public class Event {
    private int eventId;
    private String name;
    private String date;
    private int capacity;
    private List<Participant> participants = new ArrayList<>();

    public Event(int eventId, String name, String date, int capacity) {
        this.eventId = eventId;
        this.name = name;
        this.date = date;
        this.capacity = capacity;
    }

    public int getEventId() {
        return eventId;
    }

    public String getName() {
        return name;
    }

    public String getDate() {
        return date;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean addParticipant(Participant p) {
        if (participants.size() < capacity) {
            participants.add(p);
            return true;
        }
        return false; // Event is full
    }

    public List<Participant> getParticipants() {
        return participants;
    }
}