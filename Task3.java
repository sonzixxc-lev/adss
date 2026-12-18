import java.util.Scanner;

public class Task3 {
    static int callsLinear = 0;
    static int callsFast = 0;

    static long modPowLinear(long a, long n, long m) {
        callsLinear++;
        if (m <= 0) {
            throw new IllegalArgumentException("Modulus m must be > 0");
        }
        if (m == 1) {
            return 0;
        }
        if (n == 0) {
            return 1 % m;
        }
        return ((a % m) * modPowLinear(a, n - 1, m)) % m;
    }

    static long modPowFast(long a, long n, long m) {
        callsFast++;
        if (m <= 0) {
            throw new IllegalArgumentException("Modulus m must be > 0");
        }
        if (m == 1) {
            return 0;
        }
        if (n == 0) {
            return 1 % m;
        }
        long half = modPowFast(a, n / 2, m);
        long res = (half * half) % m;
        if (n % 2 != 0) {
            res = (res * (a % m)) % m;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long n = sc.nextLong();
        long m = sc.nextLong();

        callsFast = 0;
        long resFast = modPowFast(a, n, m);

        if (n <= 5000) {
            callsLinear = 0;
            long resLinear = modPowLinear(a, n, m);
            System.out.println("Linear: " + resLinear + " (calls: " + callsLinear + ")");
        } else {
            System.out.println("Linear: skipped (StackOverflowError risk for large n)");
        }
        System.out.println("Fast:   " + resFast + " (calls: " + callsFast + ")");
    }
}
