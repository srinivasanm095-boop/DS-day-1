import java.util.Scanner;
public class Part3_Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        boolean allPositive = true;
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            if (arr[i] <= 0) {
                allPositive = false;
            }
        }
        if (allPositive) {
            System.out.println("All elements are positive");
        } else {
            System.out.println("Array contains zero or negative elements");
        }
    }
}
