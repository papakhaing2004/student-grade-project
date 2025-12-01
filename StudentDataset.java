package src.ParentDashboard;

import java.util.ArrayList;
import java.util.List;

public class StudentDataset {
    private static List<Student> students = new ArrayList<>();

    static {
        students.add(new Student("John Doe", 10, 85, 78, 82, 15, 40));
        students.add(new Student("Jane Smith", 9, 90, 85, 87, 18, 45));
        students.add(new Student("Alex Brown", 11, 70, 60, 65, 10, 32));
        // ...add more for demo, or read from CSV if you prefer
    }

    public static Student findStudent(String name, int grade) {
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name) && s.getGrade() == grade) {
                return s;
            }
        }
        return null;
    }
}