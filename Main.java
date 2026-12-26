import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Java marks: ");
        int a = sc.nextInt();

        System.out.print("Enter Python marks: ");
        int b = sc.nextInt();

        System.out.print("Enter Maths marks: ");
        int c = sc.nextInt();

        if (a < 0 || a > 100 ||
    b < 0 || b > 100 ||
    c < 0 || c > 100) {

    System.out.println("Invalid marks!");
    sc.close();
    return;
} 
        int total = a + b + c;
        double percentage = total / 3.0;

        System.out.println("Total: " + total);
        System.out.println("Percentage: " + percentage);

        if (a >= 35 && b >= 35 && c >= 35) {
    System.out.println("Result: PASS");
} else {
    System.out.println("Result: FAIL");
}
        if (a < 35 || b < 35 || c < 35) {
    System.out.println("Grade: F");
} else if (percentage >= 90) {
    System.out.println("Grade: A+");
} else if (percentage >= 80) {
    System.out.println("Grade: A");
} else if (percentage >= 70) {
    System.out.println("Grade: B");
} else if (percentage >= 60) {
    System.out.println("Grade: C");
} else {
    System.out.println("Grade: D");
}
        sc.close();
    }
}
