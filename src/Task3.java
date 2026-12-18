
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

        if (n % 2 != 0) {
            result = (result * a) % m;
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a, n and m:");
        long a = sc.nextLong();
        int n = sc.nextInt();
        long m = sc.nextLong();

        if (n < 0 || m <= 0) {
            System.out.println("Invalid input");
        } else {
            int[] calls1 = {0};
            int[] calls2 = {0};

            long result1 = power1(a, n, m, calls1);
            long result2 = power2(a, n, m, calls2);

            System.out.println("First result: " + result1);
            System.out.println("First function calls: " + calls1[0]);

            System.out.println("Second result: " + result2);
            System.out.println("Second function calls: " + calls2[0]);
        }

        sc.close();
    }
}
