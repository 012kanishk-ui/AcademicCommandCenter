import java.util.*;

public class Analytics {

    static void show(Student s) {
        Map<String, Integer> studiedMap = new HashMap<>();
        Map<String, Integer> targetMap = new HashMap<>();

        for (Subject sub : s.subjects) {
            targetMap.put(sub.name, sub.targetHours);
        }

        for (StudySession ss : s.sessions) {
            studiedMap.put(
                ss.subject,
                studiedMap.getOrDefault(ss.subject, 0) + ss.hours
            );
        }

        System.out.println("\n--- Study Analytics ---");

        for (String subject : targetMap.keySet()) {
            int studied = studiedMap.getOrDefault(subject, 0);
            int target = targetMap.get(subject);

            if (studied >= target) {
                System.out.println(subject + ": " + studied +
                        " hrs studied | Target: " + target +
                        " hrs | On Track ✅");
            } else {
                System.out.println(subject + ": " + studied +
                        " hrs studied | Target: " + target +
                        " hrs | Behind by " + (target - studied) + " hrs");
            }
        }
    }
}