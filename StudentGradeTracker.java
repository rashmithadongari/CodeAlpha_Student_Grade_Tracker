import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker{

    static class StudentData {
        String name;
        int marks;
        char grade;

        StudentData(String name, int marks) {
            this.name = name;
            this.marks = marks;
            this.grade = calculateGrade(marks);
        }

        static char calculateGrade(int marks) {
            if (marks >= 90)
                return 'A';
            else if (marks >= 80)
                return 'B';
            else if (marks >= 70)
                return 'C';
            else if (marks >= 60)
                return 'D';
            else
                return 'F';
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<StudentData> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Marks: ");
            int marks = sc.nextInt();
            sc.nextLine();

            students.add(new StudentData(name, marks));
        }

        int total = 0;
        int highest = students.get(0).marks;
        int lowest = students.get(0).marks;
        String highestStudent = students.get(0).name;
        String lowestStudent = students.get(0).name;

        System.out.println("\n===== STUDENT REPORT =====");
        System.out.printf("%-15s %-10s %-10s\n", "Name", "Marks", "Grade");

        for (StudentData s : students) {
            System.out.printf("%-15s %-10d %-10c\n", s.name, s.marks, s.grade);

            total += s.marks;

            if (s.marks > highest) {
                highest = s.marks;
                highestStudent = s.name;
            }

            if (s.marks < lowest) {
                lowest = s.marks;
                lowestStudent = s.name;
            }
        }

        double average = (double) total / students.size();

        System.out.println("\n===== SUMMARY =====");
        System.out.printf("Average Marks: %.2f\n", average);
        System.out.println("Highest Score: " + highest + " (" + highestStudent + ")");
        System.out.println("Lowest Score : " + lowest + " (" + lowestStudent + ")");

        sc.close();
    }
}