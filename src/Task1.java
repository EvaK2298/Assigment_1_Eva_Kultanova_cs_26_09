
import java.util.Scanner;
public class Task1 {

    public static int digitSum(int n, int base, int[] calls) {
        calls[0]++;

        if (n == 0) {
            return 0;

        }

        return (n % base) + digitSum(n / base, base, calls);
    }

    public static void main(String[] args) {
        System.out.println("Enter the number: ");
        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();

        int[] calls = {0};

        System.out.println("The result in base 10 is " +
                digitSum(number, 10, calls));
        System.out.println("Function calls: " + calls[0]);

        calls[0] = 0;

        System.out.println("The result in base 2 is " +
                digitSum(number, 2, calls));
        System.out.println("Function calls: " + calls[0]);

        sc.close();
    }
}

