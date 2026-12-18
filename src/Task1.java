import java.util.Scanner;

public class Task1 {

    public static int digitSum(long n, int b, int[] calls) {
        calls[0]++;

        if (n == 0) {
            return 0;
        }

        return (int)(n % b) + digitSum(n / b, b, calls);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number and base (10 or 2):");

        long n = sc.nextLong();
        int b = sc.nextInt();

        int[] calls = {0};

        if (b != 2 && b != 10) {
            System.out.println("Invalid base");
        } else {
            long number = Math.abs(n);

            int result = digitSum(number, b, calls);

            System.out.println("Sum of digits: " + result);
            System.out.println("Function calls: " + calls[0]);
        }

        sc.close();
    }
}
