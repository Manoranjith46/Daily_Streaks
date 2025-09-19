import java.util.Scanner;

public class Print_1_to_n {

    public static int count = 1;
    public static void Print(int n){
        if(count > n) return;
        System.out.print(count++ + " ");
        Print(n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number : ");
        int num = sc.nextInt();
        System.out.print("The Numbers 1 to "+ num+" is : ");
        Print(num);
    }
}