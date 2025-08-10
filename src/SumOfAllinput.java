// Q : - Keep taking numbers as inputs till the user enters ‘x’, after that print sum of all.
import java.util.Scanner;

public class SumOfAllinput {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String ch = "x";
        int sum = 0;

        while(true){
            System.out.println("Enter a Number :");
            int num = in.nextInt();
            sum += num;

            System.out.println("To Get sum of all Input ,Enter 'x' :");
            String s = in.next();
            if(s.equals(ch)){
                System.out.println("Sum of all number is : " +sum);
                break;
            }

        }
    }
}
