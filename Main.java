
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String choice;

        do {
            System.out.println("\n=== STUDENT MARKS CALCULATOR ===");

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter roll number: ");
            String roll = sc.nextLine();

            int a = readMarks(sc, "Java");
            int b = readMarks(sc, "Python");
            int c = readMarks(sc, "Maths");

            int total = a + b + c;
            double percentage = total / 3.0;

            boolean pass = a >= 35 && b >= 35 && c >= 35;
            String grade;

            if (!pass) {
                grade = "F";
            } else if (percentage >= 90) {
                grade = "A+";
            } else if (percentage >= 80) {
                grade = "A";
            } else if (percentage >= 70) {
                grade = "B";
            } else if (percentage >= 60) {
                grade = "C";
            } else {
                grade = "D";
            }

            System.out.println("\n========== REPORT CARD ==========");
            System.out.println("Name       : " + name);
            System.out.println("Roll No    : " + roll);
            System.out.println("Java       : " + a);
            System.out.println("Python     : " + b);
            System.out.println("Maths      : " + c);
            System.out.println("Total      : " + total + "/300");
            System.out.printf("Percentage : %.2f%%%n", percentage);
            System.out.println("Result     : " + (pass ? "PASS" : "FAIL"));
            System.out.println("Grade      : " + grade);
            System.out.println("=================================");

            System.out.print("Add another student? (yes/no): ");
            choice = sc.nextLine();

        } while (choice.equalsIgnoreCase("yes"));

        System.out.println("Thank you!");
        sc.close();
    }

    static int readMarks(Scanner sc, String subject) {

        while (true) {
            System.out.print("Enter " + subject + " marks: ");

            if (sc.hasNextInt()) {
                int marks = sc.nextInt();
                sc.nextLine();

                if (marks >= 0 && marks <= 100) {
                    return marks;
                }
            } else {
                sc.nextLine();
            }

            System.out.println("Invalid marks! Enter 0 to 100.");
        }
    }
}
