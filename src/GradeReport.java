import java.util.ArrayList;

public class GradeReport {

    public Student getTopStudent(ArrayList<Student> students) {
        if (students.isEmpty()) return null;

        Student best = students.get(0);

        for (Student s : students) {
            if (s.getAverage() > best.getAverage()) {
                best = s;
            }
        }
        return best;
    }

    public int countPassing(ArrayList<Student> students) {
        int count = 0;
        for (Student s : students) {
            if (s.isPassing()) count++;
        }
        return count;
    }

    public double highestGrade(ArrayList<Student> students) {
        double max = 0;
        for (Student s : students) {
            for (double g : s.getGrades()) {
                if (g > max) max = g;
            }
        }
        return max;
    }

    public double lowestGrade(ArrayList<Student> students) {
        double min = 100;
        for (Student s : students) {
            for (double g : s.getGrades()) {
                if (g < min) min = g;
            }
        }
        return min;
    }
}
