import java.util.Scanner;

public class Task2 {

    public static void readArray(int[] arr, int index, Scanner sc) {
        if (index == arr.length) {
            return;
        }

        arr[index] = sc.nextInt();
        readArray(arr, index + 1, sc);
    }

    public static int findMax(int[] arr, int index, int[] calls) {
        calls[0]++;

        if (index == arr.length - 1) {
            return arr[index];
        }

        int max = findMax(arr, index + 1, calls);

        if (arr[index] > max) {
            return arr[index];
        }

        return max;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the array size: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Array must not be empty");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter the array elements: ");
        readArray(arr, 0, sc);

        int[] calls = {0};

        int result = findMax(arr, 0, calls);

        System.out.println("The maximum is " + result);
        System.out.println("Function calls: " + calls[0]);

        sc.close();
    }
}