import java.util.Scanner;
public class Part2_Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());
        int product = 1;
        if (n == 0) {
            product = 0;
        }
        while (n > 0) {
            product *= n % 10;
            n /= 10;
        }
        System.out.println("Product of digits: " + product);
    }
}
