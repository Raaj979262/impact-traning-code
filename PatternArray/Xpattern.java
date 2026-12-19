package PatternArray;
import java.util.Scanner;
public class Xpattern {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size");
        int n = sc.nextInt();
        sc.close();
         for (int i = 0; i < n; i++){
            for(int j= 0;j<n;j++){
                 if (j == i || j == n - i - 1) {
                    System.out.print("X ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
         } 
        

        sc.close();
    }
    
    
}
