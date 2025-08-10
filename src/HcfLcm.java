// Q : - Take 2 numbers as inputs and find their HCF and LCM.
import java.util.Scanner;

public class HcfLcm {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter First Number :");
        int num1 = in.nextInt();
        System.out.print("Enter Second Number :");
        int num2 = in.nextInt();
        int HCF = 0;
        for(int i=1; i<=num1; i++){
            if(num1%i==0 && num2%i==0){
                HCF = i;
            }
        }
        System.out.println("HCF of Given Numbers is :"+HCF);
        int LCM = (num1*num2)/HCF;
        System.out.println("LCM of Given Number is :"+LCM);
    }
}
