import java.util.Scanner;

public class Sum_of_n_numbers {

    public static int Sum(int n){
        if(n == 1) return 1;
        return n+Sum(--n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number : ");
        int n = sc.nextInt();
        System.out.println("The Sum of " + n + " is : "+Sum(n));
    }
}
