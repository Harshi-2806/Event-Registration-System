import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        RegistrationSystem system = new RegistrationSystem();

        while (true) {
            System.out.println("\n===== EVENT REGISTRATION SYSTEM =====");
            System.out.println("1. Add Event");
            System.out.println("2. Add Participant");
            System.out.println("3. Register Participant to Event");
            System.out.println("4. Show Events");
            System.out.println("5. Show Participants");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Event ID: ");
                    int eid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Event Name: ");
                    String ename = sc.nextLine();
                    System.out.print("Date: ");
                    String date = sc.nextLine();
                    System.out.print("Capacity: ");
                    int cap = sc.nextInt();

                    system.addEvent(new Event(eid, ename, date, cap));
                    break;

                case 2:
                    System.out.print("Participant ID: ");
                    int pid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: ");
                    String pname = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    system.addParticipant(new Participant(pid, pname, email));
                    break;

                case 3:
                    System.out.print("Enter Event ID: ");
                    int evId = sc.nextInt();
                    System.out.print("Enter Participant ID: ");
                    int partId = sc.nextInt();

                    system.registerParticipant(evId, partId);
                    break;

                case 4:
                    system.showEvents();
                    break;

                case 5:
                    system.showParticipants();
                    break;

                case 6:
                    System.out.println("Goodbye!");
                    sc.close();      // ✅ Close scanner before exiting
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}