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

        sc.close();
    }
}
