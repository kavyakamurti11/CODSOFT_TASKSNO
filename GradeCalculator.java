import java.util.Scanner;

public class Task1_STUDENT GRADE CALCULATOR {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();
        sc.nextLine();                      // clears the Enter key

        String[] subjects = new String[n];
        int[] marks = new int[n];
        int total = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Enter subject " + (i + 1) + " name: ");
            subjects[i] = sc.nextLine();

            System.out.print("Enter marks in " + subjects[i] + " (out of 100): ");
            marks[i] = sc.nextInt();
            sc.nextLine();                  // clears the Enter key

            total = total + marks[i];
        }

        double average = (double) total / n;

        String grade;
        if (average >= 90) {
            grade = "A+";
        } else if (average >= 80) {
            grade = "A";
        } else if (average >= 70) {
            grade = "B";
        } else if (average >= 60) {
            grade = "C";
        } else if (average >= 50) {
            grade = "D";
        } else if (average >= 40) {
            grade = "E";
        } else {
            grade = "Fail";
        }

        System.out.println("\n----- RESULT -----");
        for (int i = 0; i < n; i++) {
            System.out.println(subjects[i] + ": " + marks[i]);
        }
        System.out.println("Total Marks: " + total);
        System.out.println("Average Percentage: " + average + "%");
        System.out.println("Grade: " + grade);
    }
}