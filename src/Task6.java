
import java.util.Scanner;

public class Task6 {
    public static void hanoi(int n, char from, char to, char aux, int[] moves, int[] calls) {
        calls[0]++;
        if (n == 0) {
            return;
        }

        hanoi(n - 1, from, aux, to, moves, calls);

        System.out.println("disk " + n + ": " + from + " -> " + to);
        moves[0]++;

        hanoi(n - 1, aux, to, from, moves, calls);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of disks:");
        int n = sc.nextInt();

        if (n < 1) {
            System.out.println("Wrong number");
            return;
        }

        int[] moves = {0};
        int[] calls = {0};

        hanoi(n, 'A', 'C', 'B', moves, calls);

        System.out.println("Total moves: " + moves[0]);
        System.out.println("Function calls: " + calls[0]);

        System.out.println("Moves for different n:");
        System.out.println("n = 1: 1");
        System.out.println("n = 2: 3");
        System.out.println("n = 3: 7");
        System.out.println("n = 4: 15");
        System.out.println("n = 5: 31");
        System.out.println("n = 6: 63");

        System.out.println("Formula: 2^n - 1");
        System.out.println("Disk 3 moves for n = 10: 128");
    }
}
