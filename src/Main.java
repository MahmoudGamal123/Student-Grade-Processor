import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        StudentManager manager = new StudentManager();
        GradeCalculator calculator = new GradeCalculator();
        GradeReport report = new GradeReport();

        int choice;

        do {
            System.out.println("\n===== STUDENT GRADE PROCESSOR =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Show Top Student");
            System.out.println("4. Count Passing Students");
            System.out.println("5. Show Highest Grade");
            System.out.println("6. Show Lowest Grade");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1 -> {
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine();

                    double[] grades = new double[5];
                    for (int i = 0; i < 5; i++) {
                        System.out.print("Enter grade " + (i + 1) + ": ");
                        grades[i] = scanner.nextDouble();
                    }
                    scanner.nextLine();

                    Student s = new Student(name, grades);
                    manager.addStudent(s);

                    System.out.println("Student added successfully!");
                }

                case 2 -> manager.displayAllStudents();

                case 3 -> {
                    Student top = report.getTopStudent(manager.getStudents());
                    if (top == null) System.out.println("No students available.");
                    else System.out.println("Top Student: " + top.getName() +
                            " | Average: " + top.getAverage());
                }

                case 4 -> {
                    int count = report.countPassing(manager.getStudents());
                    System.out.println("Passing Students: " + count);
                }

                case 5 -> {
                    System.out.println("Highest Grade: " +
                            report.highestGrade(manager.getStudents()));
                }

                case 6 -> {
                    System.out.println("Lowest Grade: " +
                            report.lowestGrade(manager.getStudents()));
                }

                case 0 -> System.out.println("Exiting...");

                default -> System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }
}
