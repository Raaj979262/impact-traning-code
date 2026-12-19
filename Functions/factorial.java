import java.util.Scanner;

public class factorial {
    public static int printFactorial(int n){
        //loop
        if(n<0){
            System.out.println("invalid Number");
            return -1;
        }
        int factorial =1;
        for(int i=n; i>=1;i--){
            factorial *= i;
           
        }
        System.out.print(factorial);
        return factorial;
    }
    public static void main( String args[]){
        Scanner sc = new Scanner(System.in);
        sc.close();
        int n = sc.nextInt();
        printFactorial(n);
        // sc.close();
    } 
}
