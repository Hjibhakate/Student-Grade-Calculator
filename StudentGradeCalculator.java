import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Input: Get student name and marks for 5 subjects
        System.out.print("Enter student's name: ");
        String studentName = scanner.nextLine();

        System.out.print("Enter marks for Subject 1: ");
        double subject1 = scanner.nextDouble();

        System.out.print("Enter marks for Subject 2: ");
        double subject2 = scanner.nextDouble();

        System.out.print("Enter marks for Subject 3: ");
        double subject3 = scanner.nextDouble();

        System.out.print("Enter marks for Subject 4: ");
        double subject4 = scanner.nextDouble();

        System.out.print("Enter marks for Subject 5: ");
        double subject5 = scanner.nextDouble();

        // Calculate total marks and average
        double totalMarks = subject1 + subject2 + subject3 + subject4 + subject5;
        double averageMarks = totalMarks / 5;

        // Output: Display Total Marks and Average
        System.out.println("\nTotal Marks: " + totalMarks);
        System.out.println("Average Marks: " + averageMarks);

        // Determine grade based on average marks
        String grade = calculateGrade(averageMarks);

        // Display the grade
        System.out.println(studentName + "'s Grade: " + grade);

        // Close the scanner
        scanner.close();
    }

    // Method to calculate grade based on average marks
    public static String calculateGrade(double average) {
        if (average >= 90) {
            return "A+";
        } else if (average >= 80) {
            return "A";
        } else if (average >= 70) {
            return "B";
        } else if (average >= 60) {
            return "C";
        } else if (average >= 50) {
            return "D";
        } else {
            return "F";
        }
    }
}
