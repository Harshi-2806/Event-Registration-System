public class Participant {
    private int participantId;
    private String name;
    private String email;

    public Participant(int participantId, String name, String email) {
        this.participantId = participantId;
        this.name = name;
        this.email = email;
    }

    public int getParticipantId() {
        return participantId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
