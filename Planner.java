import java.util.Scanner;

public class Planner {
    static Scanner sc = new Scanner(System.in);
    static Student student = new Student("Default Student");
    static Admin admin = new Admin();

    public static void start() {
        while (true) {
            System.out.println("\n=== Academic Command Center ===");
            System.out.println("Enter 1 for Student");
            System.out.println("Enter 2 for Admin");
            System.out.println("Enter 3 to Exit");
            System.out.print("Your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) studentMenu();
            else if (choice == 2) adminMenu();
            else if (choice == 3) {
                System.out.println("Exiting system. Goodbye.");
                break;
            } else {
                System.out.println("Invalid input.");
            }
        }
    }

    static void studentMenu() {
        while (true) {
            System.out.println("\n--- Student Menu ---");
            System.out.println("Enter 1 to Add Subject");
            System.out.println("Enter 2 to Log Study Session");
            System.out.println("Enter 3 to View Analytics");
            System.out.println("Enter 4 to Go Back");
            System.out.print("Your choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) student.addSubject(sc);
            else if (ch == 2) student.logSession(sc);
            else if (ch == 3) Analytics.show(student);
            else if (ch == 4) break;
            else System.out.println("Invalid input.");
        }
    }

    static void adminMenu() {
        System.out.println("\n--- Admin View ---");
        admin.viewData();
    }
}