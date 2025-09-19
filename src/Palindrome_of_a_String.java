import java.util.Scanner;

public class Palindrome_of_a_String {
    public static boolean Rev(String str,int start,int end){
        if(start >= end) return true;
        if(str.charAt(start) != str.charAt(end)) return false;
        return Rev(str,start + 1,end - 1);
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the String : ");
        String str = sc.nextLine();
        if(Rev(str.toLowerCase(),0,str.length()-1)){
            System.out.println("The Given String is Palindrome");
        }else{
            System.out.println("The Given String is  Not a Palindrome");
        }
    }
}