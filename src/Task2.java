
import java.util.Scanner;

public class Task2 {
    public static void readArray(int[] arr, int index, Scanner sc, int[] calls) {
        calls[0]++;
        if (index == arr.length) {
            return;
        }
        arr[index] = sc.nextInt();
        readArray(arr, index + 1, sc, calls);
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
        System.out.println("Enter array size:");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Wrong array size");
            return;
        }

        int[] arr = new int[n];
        int[] readCalls = {0};
        int[] calls = {0};

        System.out.println("Enter array elements:");
        readArray(arr, 0, sc, readCalls);

        System.out.println("Maximum: " + findMax(arr, 0, calls));
        System.out.println("The number of calls " + calls[0]);
        System.out.println("Read calls " + readCalls[0]);
    }
}

