package Arrayone1;
import java.util.*;

public class DUPLICATE_ELEMENT {
    static int maxDistance(int [] arr){
        int result = 0;

        for(int i=0;i<arr.length - 1;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i] == arr[j]){
                    result = Math.max(result, j-i);
                }
            }
        }
        return result;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array= ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        sc.close();
        System.out.print("Enter the elements of the array= " );
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Maximum distance between duplicate element = " + maxDistance(arr));
    }
}
