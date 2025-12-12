src/
│
├── Student.java            → Represents a student with 5 grades
├── GradeCalculator.java    → Performs all grade-related calculations
├── GradeReport.java        → Generates performance and statistics reports
├── StudentManager.java     → Manages adding/searching/displaying students
└── Main.java               → Console menu (App entry point)
+------------------+
|     Student      |
+------------------+
| - name:String    |
| - grades:double[]|
+------------------+
| + getAverage()   |
| + getLetterGrade()|
| + isPassing()    |
+------------------+

+-------------------------+
|    GradeCalculator      |
+-------------------------+
| + calculateAverage()    |
| + calculateLetterGrade()|
| + calculateGPA()        |
+-------------------------+

+-------------------------+
|      GradeReport        |
+-------------------------+
| + getTopStudent()       |
| + countPassing()        |
| + highestGrade()        |
| + lowestGrade()         |
+-------------------------+

+-------------------------+
|    StudentManager       |
+-------------------------+
| - students:ArrayList    |
+-------------------------+
| + addStudent()          |
| + findStudent()         |
| + displayAllStudents()  |
| + getStudents()         |
+-------------------------+

Main  → uses all classes
