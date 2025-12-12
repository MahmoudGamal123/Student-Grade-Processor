public class Student {
    private String name;
    private double[] grades;  // 5 grades

    public Student(String name, double[] grades) {
        setName(name);
        setGrades(grades);
    }

    // Getters
    public String getName() { return name; }
    public double[] getGrades() { return grades; }

    // Setters
    public void setName(String name) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Name cannot be empty.");
        if (!name.matches("[a-zA-Z ]+"))
            throw new IllegalArgumentException("Name must contain only letters.");
        this.name = name;
    }

    public void setGrades(double[] grades) {
        if (grades.length != 5)
            throw new IllegalArgumentException("Student must have 5 grades.");

        for (double g : grades) {
            if (g < 0 || g > 100)
                throw new IllegalArgumentException("Grade must be between 0 and 100.");
        }

        this.grades = grades;
    }

    public double getAverage() {
        double sum = 0;
        for (double g : grades) sum += g;
        return sum / grades.length;
    }

    // Get letter grade
    public char getLetterGrade() {
        double avg = getAverage();
        if (avg >= 90) return 'A';
        else if (avg >= 80) return 'B';
        else if (avg >= 70) return 'C';
        else if (avg >= 60) return 'D';
        else return 'F';
    }

    public boolean isPassing() {
        return getAverage() >= 60;
    }
}
