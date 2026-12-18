
import java.util.Scanner;

public class Task4 {
    public static long G(long p, long q, int n, long[] calls) {
        calls[0]++;
        if (n == 0) {
            return p;
        }
        if (n == 1) {
            return q;
        }
        return G(p, q, n - 1, calls) + G(p, q, n - 2, calls);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter p, q and n:");
        long p = sc.nextLong();
        long q = sc.nextLong();
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Wrong n");
            return;
        }

        long[] calls = {0};
        System.out.println("G(n): " + G(p, q, n, calls));
        System.out.println("The number of calls: " + calls[0]);

        long[] c1 = {0};
        System.out.println("G(20), p=0, q=1: " + G(0, 1, 20, c1));
        System.out.println("Calls: " + c1[0]);

        long[] c2 = {0};
        System.out.println("G(20), p=2, q=5: " + G(2, 5, 20, c2));
        System.out.println("Calls: " + c2[0]);

        long[] c5 = {0};
        G(0, 1, 5, c5);
        System.out.println("n = 5, calls: " + c5[0]);

        long[] c10 = {0};
        G(0, 1, 10, c10);
        System.out.println("n = 10, calls: " + c10[0]);

        long[] c15 = {0};
        G(0, 1, 15, c15);
        System.out.println("n = 15, calls: " + c15[0]);

        long[] c20 = {0};
        G(0, 1, 20, c20);
        System.out.println("n = 20, calls: " + c20[0]);
    }
}
