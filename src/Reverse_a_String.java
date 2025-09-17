import java.util.Scanner;

public class Reverse_a_String {
    public static void Rev(String str,int n){
        if(n < 0) return;
        System.out.print(str.charAt(n));
        Rev(str,n-1);
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the String : ");
        String str = sc.nextLine();
        Rev(str,str.length()-1);
    }
}
