
import java.util.Scanner;

public class Task3 {
    public static long power1(long a, int n, long m, long[] calls) {
        calls[0]++;
        if (n == 0) {
            return 1 % m;
        }
        return (a * power1(a, n - 1, m, calls)) % m;
    }

    public static long power2(long a, int n, long m, long[] calls) {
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

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a, n and m:");
        int a = sc.nextInt();
        int n = sc.nextInt();
        int m = sc.nextInt();

        if (n < 0 || m <= 0) {
            System.out.println("Wrong input");
            return;
        }

        long base = a % m;
        if (base < 0) {
            base = base + m;
        }

        long[] calls1 = {0};
        long[] calls2 = {0};

        System.out.println("First result: " + power1(base, n, m, calls1));
        System.out.println("First calls: " + calls1[0]);

        System.out.println("Second result: " + power2(base, n, m, calls2));
        System.out.println("Second calls: " + calls2[0]);

        long[] xCalls1 = {0};
        long[] xCalls2 = {0};

        System.out.println("3^324 mod 1000:");
        System.out.println("First result: " + power1(3, 324, 1000, xCalls1));
        System.out.println("First calls: " + xCalls1[0]);
        System.out.println("Second result: " + power2(3, 324, 1000, xCalls2));
        System.out.println("Second calls: " + xCalls2[0]);

        long[] c1 = {0};
        long[] c2 = {0};
        power1(3, 10, 1000, c1);
        power2(3, 10, 1000, c2);
        System.out.println("n = 10");
        System.out.println("First calls: " + c1[0]);
        System.out.println("Second calls: " + c2[0]);

        long[] c3 = {0};
        long[] c4 = {0};
        power1(3, 100, 1000, c3);
        power2(3, 100, 1000, c4);
        System.out.println("n = 100");
        System.out.println("First calls: " + c3[0]);
        System.out.println("Second calls: " + c4[0]);

        long[] c5 = {0};
        long[] c6 = {0};
        power1(3, 1000, 1000, c5);
        power2(3, 1000, 1000, c6);
        System.out.println("n = 1000");
        System.out.println("First calls: " + c5[0]);
        System.out.println("Second calls: " + c6[0]);
    }
}

