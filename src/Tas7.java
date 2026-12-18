
import java.util.Scanner;

public class Tas7  {
    public static void permute(String s, String result, int index, int[] calls) {
        calls[0]++;

        if (s.length() == 0) {
            System.out.println(result);
            return;
        }

        if (index == s.length()) {
            return;
        }

        if (s.indexOf(s.charAt(index)) != index) {
            permute(s, result, index + 1, calls);
            return;
        }

        String next = s.substring(0, index) + s.substring(index + 1);
        permute(next, result + s.charAt(index), 0, calls);
        permute(s, result, index + 1, calls);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String s = sc.nextLine();

        if (s.length() == 0) {
            System.out.println("Empty string");
            return;
        }

        int[] calls = {0};
        permute(s, "", 0, calls);

        System.out.println("The number of calls: " + calls[0]);
    }
}

