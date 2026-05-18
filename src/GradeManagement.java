import java.util.ArrayList;
import java.util.Scanner;

public class GradeManagement {
    public static void main(String[] args){
        ArrayList<Student> studentList = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Welcome to the Student Grade Management System ===");

        while (true) {
            System.out.print("\nEnter student name (or type 'exit' to finish): ");
            String name = sc.nextLine().trim();

            if(name.equalsIgnoreCase("exit")){
                break;
            }
            if(name.isEmpty()){
                System.out.println("Name cannot be empty. Please tru again.");
                continue;
            }
            double grade = -1;
            while (true){
                System.out.print("Enter grade for " + name +" (0 - 100): ");
                String input = sc.nextLine();
                try {
                    grade = Double.parseDouble(input);
                    if (grade >= 0 && grade <= 100) {
                        break;
                    } else {
                        System.out.println("Invalid input. Grade must be between 0 and 100.");
                    }
                } catch (NumberFormatException e){
                    System.out.println("Invalid input. Please enter a valid numerical grade.");
                }
            }
            studentList.add(new Student(name, grade));
        }
        if (studentList.isEmpty()) {
            System.out.println("\nNo student data entered. Goodbye!");
        } else {
            displayIndexedSummary(studentList);
        }
        sc.close();
    }
    private static void displayIndexedSummary(ArrayList<Student> students) {
        double total = 0;
        double highest = students.get(0).getGrade();
        double lowest = students.get(0).getGrade();
        String highestStudent = students.get(0).getName();
        String lowestStudent = students.get(0).getName();

        System.out.println("\n=============================================");
        System.out.println("                STUDENT REPORT               ");
        System.out.println("=============================================");
        System.out.printf("%-8s | %-20s | %-10s\n", "Index", "Student Name", "Grade");
        System.out.println("---------------------------------------------");

        for (int i = 0; i<students.size();i++){
           Student student = students.get(i);
           double currentGrade = student.getGrade();
           total += currentGrade;

            System.out.printf("#%-7d | %-20s | %-10.2f\n", (i + 1), student.getName(), currentGrade);

            if (currentGrade > highest){
                highest = currentGrade;
                highestStudent = student.getName();
            }

            if(currentGrade < lowest){
                lowest = currentGrade;
                lowestStudent = student.getName();
            }
        }
        double average = total / students.size();

        System.out.println("=============================================");
        System.out.println("                STATISTICS SUMMARY           ");
        System.out.println("=============================================");
        System.out.printf("Total Students : %d\n", students.size());
        System.out.printf("Average Score  : %.2f\n", average);
        System.out.printf("Highest Score  : %.2f (%s)\n", highest, highestStudent);
        System.out.printf("Lowest Score   : %.2f (%s)\n", lowest, lowestStudent);
        System.out.println("=============================================");
    }
}
