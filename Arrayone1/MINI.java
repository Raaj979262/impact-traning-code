package Arrayone1;
import java.util.*;
public class MINI {
    // Function to find the minimum element in an array
    static int findMinimum(int[] arr){



        int min = arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]<min){
                min = arr[i];
            }
        }
        return min;
    }
    //boolean function to check if a target value exists in the array
    static boolean containsTarget(int[] arr, int target){
        for(int val : arr){
            if(val == target){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        sc.close();
        System.out.println("Enter elements: ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int minimum = findMinimum(arr);
        System.out.println("The minimum: " + minimum);
        System.out.print("Enter target value: ");
        int target = sc.nextInt();
        boolean exists = containsTarget(arr, target);
        System.out.println("Target exists? " + exists);
    }
}