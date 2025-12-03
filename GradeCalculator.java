import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input
        System.out.print("Enter marks of Subject 1: ");
        int s1 = sc.nextInt();

        System.out.print("Enter marks of Subject 2: ");
        int s2 = sc.nextInt();

        System.out.print("Enter marks of Subject 3: ");
        int s3 = sc.nextInt();

        // Calculate total and average
        int total = s1 + s2 + s3;
        double average = total / 3.0;

        // Calculate grade
        char grade;
        if (average >= 90) grade = 'A';
        else if (average >= 75) grade = 'B';
        else if (average >= 60) grade = 'C';
        else grade = 'F';

        // Output
        System.out.println("\n------- Result -------");
        System.out.println("Total Marks\t: " + total);
        System.out.println("Average\t\t: " + average);
        System.out.println("Grade\t\t: " + grade);
    }
}
