import java.util.*;

public class Student {
    String name;
    List<Subject> subjects = new ArrayList<>();
    List<StudySession> sessions = new ArrayList<>();

    public Student(String name) {
        this.name = name;
    }

    void addSubject(Scanner sc) {
        System.out.print("Subject name: ");
        String name = sc.nextLine();
        System.out.print("Weekly target hours: ");
        int target = sc.nextInt();
        sc.nextLine();

        subjects.add(new Subject(name, target));
        FileManager.saveSubject(name, target);
        System.out.println("Subject added.");
    }

    void logSession(Scanner sc) {
        System.out.print("Subject: ");
        String subject = sc.nextLine();
        System.out.print("Hours studied: ");
        int hrs = sc.nextInt();
        sc.nextLine();

        sessions.add(new StudySession(subject, hrs));
        FileManager.saveSession(subject, hrs);
        System.out.println("Session logged.");
    }
}