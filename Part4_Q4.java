import java.util.Scanner;
public class Part4_Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N (number of rows): ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n * 3; j++) {
                System.out.print(((j - 1) % 3 + 1) + " ");
            }
            System.out.println();
        }
    }
}
