public class GradeCalculator {

    public double calculateAverage(Student s) {
        return s.getAverage();
    }

    public char calculateLetterGrade(Student s) {
        return s.getLetterGrade();
    }

    public double calculateGPA(Student s) {
        char grade = s.getLetterGrade();
        return switch (grade) {
            case 'A' -> 4.0;
            case 'B' -> 3.0;
            case 'C' -> 2.0;
            case 'D' -> 1.0;
            default -> 0.0;
        };
    }
}
