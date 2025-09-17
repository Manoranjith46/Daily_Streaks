import java.util.Scanner;

public class Count_digits_in_a_Number {
    public static int count = 0;
    public static int Count(int n){
        if(n == 0) return count;
        ++count;
        return Count(n/10);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number : ");
        int n = sc.nextInt();
        System.out.println("The Number Digits in a Given Number is : " + Count(n));
    }
}