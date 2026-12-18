import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task7 {
    static long calls = 0;

    static void generateNoBB(int n, String current, List<String> results) {
        calls++;
        if (n < 0) {
            throw new IllegalArgumentException("n must be >= 0");
        }
        if (current.length() == n) {
            results.add(current);
            return;
        }
        generateNoBB(n, current + "a", results);
        if (!current.endsWith("b")) {
            generateNoBB(n, current + "b", results);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        calls = 0;
        List<String> results = new ArrayList<>();
        generateNoBB(n, "", results);
        System.out.println(String.join(" ", results));
        System.out.println("Total strings: " + results.size() + " (calls: " + calls + ")");
    }
}
