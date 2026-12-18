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

        return calculateG(n - 1, p, q, calls) +
                calculateG(n - 2, p, q, calls);
    }

    public static void testCalls(int[] values, int index) {
        if (index == values.length) {
            return;
        }

        int n = values[index];

        int[] calls = {0};

        calculateG(n, 0, 1, calls);

        System.out.println("n = " + n);
        System.out.println("Function calls: " + calls[0]);
        System.out.println();

        testCalls(values, index + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter p, q and n: ");

        long p = sc.nextLong();
        long q = sc.nextLong();
        int n = sc.nextInt();

        int[] calls = {0};

        long result = calculateG(n, p, q, calls);

        System.out.println("G(" + n + ") = " + result);
        System.out.println("Function calls: " + calls[0]);

        System.out.println();

        int[] calls1 = {0};
        long result1 = calculateG(20, 0, 1, calls1);

        System.out.println("G(20) for p=0, q=1: " + result1);

        int[] calls2 = {0};
        long result2 = calculateG(20, 2, 5, calls2);

        System.out.println("G(20) for p=2, q=5: " + result2);

        System.out.println();

        System.out.println("Call measurements:");

        int[] values = {5, 10, 15, 20};
        testCalls(values, 0);

        sc.close();
    }
}