// Q : - Take two numbers and print the sum of both.
import java.util.Scanner;

public class SumOfTwoNumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter First Number :");
        int num1 = in.nextInt();
        System.out.print("Enter second Number : ");
        int num2 = in.nextInt();

        System.out.println("Sum of Two Number is :" +(num1 + num2));
    }
}
