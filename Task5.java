import java.util.Scanner;

public class Task5 {
    static int calls = 0;

    static void mystery(int n) {
        calls++;
        if (n <= 0) {
            return;
        }
        System.out.println(n);
        mystery(n - 2);
        System.out.println(n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        calls = 0;
        mystery(n);
        System.out.println("calls: " + calls);
    }
}
