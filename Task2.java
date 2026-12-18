import java.util.Scanner;

public class Task2 {
    static int calls = 0;

    static long arrayMax(long[] arr, int n) {
        calls++;
        if (n <= 0) {
            throw new IllegalArgumentException("Array must not be empty");
        }
        if (n == 1) {
            return arr[0];
        }
        long m = arrayMax(arr, n - 1);
        return arr[n - 1] > m ? arr[n - 1] : m;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] arr = new long[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLong();
        }
        calls = 0;
        long res = arrayMax(arr, n);
        System.out.println(res + " (calls: " + calls + ")");
    }
}
