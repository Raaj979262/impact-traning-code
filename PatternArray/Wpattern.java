package PatternArray;
import java.util.Scanner;

public class Wpattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size:");
        int n = sc.nextInt();

        sc.close();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                // Conditions for W
                if (j == 1 || j == n || (i == j && i > n/2) || (i + j == n + 1 && i > n/2)) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}
