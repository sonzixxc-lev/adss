import java.util.Scanner;

public class Task1 {
    static int calls = 0;

    static long sumDigits(long n, int b) {
        calls++;
        if (n < 0) {
            n = -n;
        }
        if (b < 2) {
            throw new IllegalArgumentException("Base must be >= 2");
        }
        if (n == 0) {
            return 0;
        }
        return (n % b) + sumDigits(n / b, b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        int b = sc.nextInt();
        calls = 0;
        long res = sumDigits(n, b);
        System.out.println(res + " (calls: " + calls + ")");
    }
}
