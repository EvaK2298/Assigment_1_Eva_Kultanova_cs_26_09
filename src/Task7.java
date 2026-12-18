import java.util.Scanner;

public class Task7 {

    public static void generatePartitions(int remaining, int candidate,
                                          String current, int[] calls) {
        calls[0]++;

        if (remaining == 0) {
            System.out.println(current);
            return;
        }

        if (candidate == 0) {
            return;
        }

        String next;

        if (current.isEmpty()) {
            next = String.valueOf(candidate);
        } else {
            next = current + " + " + candidate;
        }

        generatePartitions(
                remaining - candidate,
                Math.min(candidate, remaining - candidate),
                next, calls
        );

        generatePartitions(
                remaining,
                candidate - 1,
                current, calls
        );
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter n:");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("n must be positive");
            sc.close();
            return;
        }

        int[] calls = {0};

        generatePartitions(n, n, "", calls);

        System.out.println("\nFunction calls: " + calls[0]);

        sc.close();
    }
}