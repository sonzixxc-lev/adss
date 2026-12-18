import java.util.Scanner;

public class Task6 {
    static long calls = 0;
    static long moves = 0;

    static void hanoi(int n, char src, char aux, char dst) {
        calls++;
        if (n <= 0) {
            return;
        }
        if (n == 1) {
            moves++;
            System.out.println("disk 1: " + src + " -> " + dst);
            return;
        }
        hanoi(n - 1, src, dst, aux);
        moves++;
        System.out.println("disk " + n + ": " + src + " -> " + dst);
        hanoi(n - 1, aux, src, dst);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        calls = 0;
        moves = 0;
        hanoi(n, 'A', 'B', 'C');
        System.out.println(moves);
    }
}
