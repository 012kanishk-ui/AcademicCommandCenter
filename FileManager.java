import java.io.*;

public class FileManager {

    static void saveSubject(String name, int target) {
        write("subjects.txt", name + "," + target);
    }

    static void saveSession(String subject, int hrs) {
        write("sessions.txt", subject + "," + hrs);
    }

    static void write(String file, String data) {
        try (FileWriter fw = new FileWriter(file, true)) {
            fw.write(data + "\n");
        } catch (Exception e) {
            System.out.println("File error.");
        }
    }

    static void readAll() {
        read("subjects.txt");
        read("sessions.txt");
    }

    static void read(String file) {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            System.out.println("\n" + file + ":");
            while ((line = br.readLine()) != null)
                System.out.println(line);
        } catch (Exception ignored) {}
    }
}