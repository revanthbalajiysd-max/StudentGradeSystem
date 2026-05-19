# Student Grade Management System

A robust, console-based Java application designed to input, track, and manage student grades dynamically. This project represents my first hands-on experience applying core Object-Oriented Programming (OOP) principles and handling data structures in Java.

## 🚀 Features
- **Dynamic Data Storage:** Uses `ArrayList` instead of fixed-size arrays to handle any number of student entries seamlessly.
- **Robust Input Validation:** Includes `try-catch` blocks to prevent crashes from accidental character entries and limits grades to a strict `0 - 100` range.
- **Automated Summary Statistics:** Automatically calculates the class average, total student count, and identifies the highest and lowest scoring students.
- **Clean Indexed Output:** Displays a tabular, perfectly aligned report utilizing Java's `System.out.printf` formatting specifiers.

## 📊 Sample Console Output

```text
=============================================
                STUDENT REPORT               
=============================================
Index    | Student Name         | Grade     
---------------------------------------------
#1       | Alice Jones          | 92.50     
#2       | Bob Smith            | 78.00     
#3       | Alexandria Vance     | 85.25     
=============================================
                STATISTICS SUMMARY           
=============================================
Total Students : 3
Average Score  : 85.25
Highest Score  : 92.50 (Alice Jones)
Lowest Score   : 78.00 (Bob Smith)
=============================================
```

🛠️ Core Concepts Demonstrated
Encapsulation & OOP: Separate blueprint object data (Student.java) from application logic execution (GradeManagement.java).

Java Collections Framework: Dynamic grouping utilizing ArrayList<E>.

Exception Handling: Robust console inputs catching NumberFormatException.

String Formatting: Aligning output precisely with format specifiers like %-20s and %.2f.

💻 How to Run This Project Locally

Clone the repository:

Bash
git clone https://github.com/revanthbalajiysd-max/StudentGradeSystem.git
Navigate to the source folder and compile the files:

Bash
javac Student.java GradeManagement.java
Execute the application:

Bash
java GradeManagement
