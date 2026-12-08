import java.util.Scanner;
public class Part5_Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int n = sc.nextInt();
        int count = 0;
        while (n > 0) {
            n /= 5;
            count++;
        }
        System.out.println("Number of divisions: " + count);
    }
}
