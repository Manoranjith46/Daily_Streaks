import java.util.Scanner;

public class Print_n_to_1 {
    public static void Print(int n){
        if(n == 0) return;
        System.out.print(n + " ");
        Print(n-1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number : ");
        int num = sc.nextInt();
        System.out.print("The Numbers " + num + " to 1 is : ");
        Print(num);
    }
}