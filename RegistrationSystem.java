import java.util.ArrayList;
import java.util.List;

public class RegistrationSystem {

    private List<Event> events = new ArrayList<>();
    private List<Participant> participants = new ArrayList<>();

    public void addEvent(Event e) {
        events.add(e);
        System.out.println("Event added successfully!");
    }

    public void addParticipant(Participant p) {
        participants.add(p);
        System.out.println("Participant added successfully!");
    }

    public void registerParticipant(int eventId, int participantId) {
        Event selectedEvent = null;
        Participant selectedParticipant = null;

        for (Event e : events) {
            if (e.getEventId() == eventId) {
                selectedEvent = e;
                break;
            }
        }

        for (Participant p : participants) {
            if (p.getParticipantId() == participantId) {
                selectedParticipant = p;
                break;
            }
        }

        if (selectedEvent == null) {
            System.out.println("Event ID not found!");
            return;
        }

        if (selectedParticipant == null) {
            System.out.println("Participant ID not found!");
            return;
        }

        boolean added = selectedEvent.addParticipant(selectedParticipant);

        if (added) {
            System.out.println("Participant registered for event successfully!");
        } else {
            System.out.println("Event is full! Registration failed.");
        }
    }

    public void showEvents() {
        System.out.println("\n--- List of Events ---");
        for (Event e : events) {
            System.out.println(
                "Event ID: " + e.getEventId() +
                ", Name: " + e.getName() +
                ", Registered: " + e.getParticipants().size()
            );
        }
    }

    public void showParticipants() {
        System.out.println("\n--- List of Participants ---");
        for (Participant p : participants) {
            System.out.println("Participant ID: " + p.getParticipantId() + ", Name: " + p.getName());
        }
    }
}