// Q : - Take a number as input and print the multiplication table for it
import java.util.Scanner;

public class MultipltionTable {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a Number :");
        int num = in.nextInt();

        for (int i=1; i<=10; i++){
            System.out.println(num +" * " +i +" = " +(num * i));
        }
    }
}
