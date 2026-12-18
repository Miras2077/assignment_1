
import java.util.Scanner;

public class Task1 {
    public static int digitSum(int n, int b, int[] calls) {
        calls[0]++;
        if (n == 0) {
            return 0;
        }
        return Math.abs(n % b) + digitSum(n / b, b, calls);
    }

    public static void main(String[] args) {
        System.out.println("Enter the number:");
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int[] calls = {0};

        System.out.println("Base 10: " + digitSum(number, 10, calls));
        System.out.println("The number of calls " + calls[0]);

        calls[0] = 0;
        System.out.println("Base 2: " + digitSum(number, 2, calls));
        System.out.println("The number of calls " + calls[0]);
    }
}

