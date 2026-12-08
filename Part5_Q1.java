import java.util.Scanner;
public class Part5_Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        long n = sc.nextLong();
        long value = 1;
        while (value <= n) {
            System.out.print(value + " ");
            if (value > Long.MAX_VALUE / 2) {
                break;
            }
            value *= 2;
        }
    }
}
