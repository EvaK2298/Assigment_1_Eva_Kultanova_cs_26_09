import java.util.Scanner;

public class Task3 {

    public static long power1(long a, int n, long m, int[] calls) {
        calls[0]++;

        if (n == 0) {
            return 1 % m;
        }

        return (a * power1(a, n - 1, m, calls)) % m;
    }

    public static long power2(long a, int n, long m, int[] calls) {
        calls[0]++;

        if (n == 0) {
            return 1 % m;
        }

        long half = power2(a, n / 2, m, calls);
        long result = (half * half) % m;

        if (n % 2 == 1) {
            result = (result * a) % m;
        }

        return result;
    }

    public static void testCalls(int[] values, int index) {
        if (index == values.length) {
            return;
        }

        int n = values[index];

        int[] calls1 = {0};
        int[] calls2 = {0};

        power1(3, n, 1000, calls1);
        power2(3, n, 1000, calls2);

        System.out.println("n = " + n);
        System.out.println("First function calls: " + calls1[0]);
        System.out.println("Second function calls: " + calls2[0]);
        System.out.println();

        testCalls(values, index + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a, n and m: ");

        long a = sc.nextLong();
        int n = sc.nextInt();
        long m = sc.nextLong();

        int[] calls1 = {0};
        int[] calls2 = {0};

        long result1 = power1(a, n, m, calls1);
        long result2 = power2(a, n, m, calls2);

        System.out.println("First result: " + result1);
        System.out.println("First function calls: " + calls1[0]);

        System.out.println("Second result: " + result2);
        System.out.println("Second function calls: " + calls2[0]);

        System.out.println();
        System.out.println("Enter your x: ");

        int x = sc.nextInt();

        int[] calls = {0};

        System.out.println("3^x mod 1000 = " +
                power2(3, x, 1000, calls));

        System.out.println();
        System.out.println("Call measurements:");

        int[] values = {10, 100, 1000};
        testCalls(values, 0);

        sc.close();
    }
}
