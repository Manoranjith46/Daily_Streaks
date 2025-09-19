import java.util.Scanner;

public class Power_of_a_Number {

    public static int Power(int pow,int exp){
        if(exp == 0) return 1;
        return pow * Power(pow,exp - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number : ");
        int a = sc.nextInt();
        System.out.print("Enter the Power : ");
        int b =sc.nextInt();
        System.out.println("The Power of the Given number is : " + Power(a,b));
    }
}