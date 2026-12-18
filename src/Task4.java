
import java.util.Scanner;

public class Task4 {

    public static long calculateG(int n, long p, long q, int[] calls) {
        calls[0]++;

        if (n == 0) {
            return p;
        }

        if (n == 1) {
            return q;
        }

        return calculateG(n - 1, p, q, calls)
                + calculateG(n - 2, p, q, calls);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter p, q and n:");
        long p = sc.nextLong();
        long q = sc.nextLong();
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("n must be non-negative");
        } else {
            int[] calls = {0};

            long result = calculateG(n, p, q, calls);

            System.out.println("G(" + n + ") = " + result);
            System.out.println("Function calls: " + calls[0]);
        }

        sc.close();
    }
}
