package Arrayone1;
import java.util.*;
public class GP {
    static void findTriplets(int [] arr, int n) {
        for(int j=1; j<n-1; j++) {
           for(int i= 0;i<j;i++){
            if(arr[j] % arr[i] == 0) {
                int r=arr[j]/arr[i];
                int third = r*arr[j];
                for(int k=j+1; k<n; k++) {
                    if(arr[k] == third) {
                        System.out.println(arr[i] + " " + arr[j] + " " + arr[k]);
                    }
                }
            }
        }
    }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] arr;
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        arr = new int[n];
        sc.close();
        System.out.println("Enter the elements of the array: ");
        for(int i=0; i<n; i++) {

            arr[i] = sc.nextInt();
        }


        findTriplets(arr, n);
    }

}
