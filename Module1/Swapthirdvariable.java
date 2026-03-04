package Module1;
import java.util.Scanner;
public class Swapthirdvariable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input numbers
        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

       /*// Swapping using third variable
        int temp = a;
        a = b;
        b = temp;*/

        // Swapping without third variable
        a = a + b;
        b = a - b;
        a = a - b;

        // Output result
        System.out.println("After swapping:");
        System.out.println("First number = " + a);
        System.out.println("Second number = " + b);

        sc.close();
    }
}