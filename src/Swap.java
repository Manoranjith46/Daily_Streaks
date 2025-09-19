import java.util.Scanner;

public class Swap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Size of the Array : ");
        int n = sc.nextInt();
        sc.nextLine();
        if (n < 10 && n > 0) {
            int[] arr = new int[n];
            System.out.print("Enter the Elements : ");
            for (int i = 0;i < n;arr[i++] = sc.nextInt());

            System.out.print("Before Swapping - ");
            for(int x : arr) {
                System.out.print(x + " ");
            }
            System.out.println();
            for(int i = 0;i < n-1;i +=2){
                int temp = arr[i];
                arr[i] = arr[i+1];
                arr[i+1] = temp;
            }

            System.out.print("After Swapping   - ");
            for (int x : arr) {
                System.out.print(x + " ");
            }
        }
        else{
            System.out.println("Invalid Array Size.");
            return;
        }
    }
}