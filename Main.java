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

        int total = a + b + c;
        double percentage = total / 3.0;

        System.out.println("Total: " + total);
        System.out.println("Percentage: " + percentage);

        if (a >= 35 && b >= 35 && c >= 35) {
    System.out.println("Result: PASS");
} else {
    System.out.println("Result: FAIL");
}
        sc.close();
    }
}
