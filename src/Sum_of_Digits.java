import java.util.Scanner;

public class Sum_of_Digits {

    public static int res = 0;
    public static int Sum(int n){
        if(n == 0) return 0;
        res = res + n%10;
        Sum(n/10);
        return res;
    }

    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.print("Enter the Number : ");
        int num = sc.nextInt();
        System.out.println("The Sum of n Numbers are : " + Sum(num));
    }
}