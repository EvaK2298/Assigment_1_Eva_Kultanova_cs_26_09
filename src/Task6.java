import java.util.Scanner;

public class Task6 {

    public static void hanoi(int n, char from, char aux, char to,
                             int[] calls, int[] moves) {
        calls[0]++;

        if (n == 0) {
            return;
        }

        hanoi(n - 1, from, to, aux, calls, moves);

        System.out.println("Disk " + n + ": " + from + " -> " + to);
        moves[0]++;

        hanoi(n - 1, aux, from, to, calls, moves);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of disks:");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid input");
        } else {
            int[] calls = {0};
            int[] moves = {0};

            hanoi(n, 'A', 'B', 'C', calls, moves);

            System.out.println("Total moves: " + moves[0]);
            System.out.println("Function calls: " + calls[0]);
        }

        sc.close();
    }
}
