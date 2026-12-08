import java.util.Scanner;
public class Part2_Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int sign = n < 0 ? -1 : 1;
        n = Math.abs(n);
        int reverse = 0;
        while (n > 0) {
            reverse = reverse * 10 + n % 10;
            n /= 10;
        }
        System.out.println("Reversed number: " + (reverse * sign));
    }
}
