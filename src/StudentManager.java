import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        for (Student s : students) {
            System.out.println("Name: " + s.getName());
            System.out.printf("Average: %.2f | Grade: %c%n",
                    s.getAverage(), s.getLetterGrade());
            System.out.println("-------------------------");
        }
    }

    public Student findStudent(String name) {
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) return s;
        }
        return null;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }
}
