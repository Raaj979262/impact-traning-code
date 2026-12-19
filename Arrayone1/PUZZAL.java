package Arrayone1;
import java.util.Scanner;
public class PUZZAL {
    static void solve(int[] arr){
        int sum= 0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        for (int i = 0;i<arr.length;i++){
            sum = sum-arr[i];
        }
    }
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int [] arr;
         System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        arr = new int[n];
        sc.close();
        for(int i=0;i<=n-1;i++){
            arr[i]=sc.nextInt();

        }
        for(int i =0;i<arr.length;i++){
            System.out.println(arr[i]+" ");
        }
        solve(arr);
    }
}
