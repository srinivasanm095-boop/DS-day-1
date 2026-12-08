import java.util.Scanner;
public class Part3_Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        int sum = 0;
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            sum += arr[i];
        }
        if (n > 0) {
            System.out.println("Average: " + (sum / (double) n));
        } else {
            System.out.println("Array is empty");
        }
    }
}
