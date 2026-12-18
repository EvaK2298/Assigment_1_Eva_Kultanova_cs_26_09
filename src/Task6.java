import java.util.Scanner;

public class Task6 {

    public static void hanoi(int n, char from, char aux, char to,
                             int[] calls, int[] moves, boolean showMoves) {
        calls[0]++;

        if (n == 0) {
            return;
        }

        hanoi(n - 1, from, to, aux, calls, moves, showMoves);

        moves[0]++;

        if (showMoves) {
            System.out.println("disk " + n + ": " + from + " -> " + to);
        }

        hanoi(n - 1, aux, from, to, calls, moves, showMoves);
    }

    public static void testMoves(int n) {
        if (n > 6) {
            return;
        }

        int[] calls = {0};
        int[] moves = {0};

        hanoi(n, 'A', 'B', 'C', calls, moves, false);

        System.out.println("n = " + n +
                ", moves = " + moves[0]);

        testMoves(n + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of disks: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Number of disks cannot be negative");
            sc.close();
            return;
        }

        int[] calls = {0};
        int[] moves = {0};

        System.out.println("\n MOVES ");

        hanoi(n, 'A', 'B', 'C', calls, moves, true);

        System.out.println("\nTotal moves: " + moves[0]);
        System.out.println("Function calls: " + calls[0]);

        System.out.println("\n MOVE MEASUREMENTS ");

        testMoves(1);

        sc.close();
    }
}