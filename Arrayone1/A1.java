package Arrayone1;
import java.util.*;
public class A1 {
    public static void main(String[] args) {
        //int[] arr = {1, 2, 3};
        //int[] arr1 = arr;
        //for (int i = 0; i < arr1.length-1; i++) {
          //  System.out.println(arr1[i] + " ");
        //}
        //arr1[2] =0;
        //System.out.println(Arrays.toString(arr));
        //}
        //int[] arr={1,2,3,4,5};
        // int n = arr2.length;
        // for(int i =0;i<=n-1;i++){
        //     System.out.print(arr2[i]+" ");
        
        // }
        // int largest=arr2[0];
        // for(int i=1;i<=n-1;i++){
        //     if(arr2[i]>largest){
        //         largest = arr2[i];

        //     }
        // }
        // System.out.println(largest);

        int[] arr;
        Scanner ic= new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = ic.nextInt();
        arr = new int[n];
        ic.close();
        for(int i=0;i<=n-1;i++){
            arr[i]=ic.nextInt();

        }
        int count =0;
        int odd =0;
        for(int i=0;i<=n-1;i++){

            if(arr[i]%2==0){
                System.out.println(arr[i]+" is even");
                count++;
            }
            else{
                System.out.println(arr[i]+" is odd");
                odd++;
            }   

        }
        System.out.println("Number of even elements: " + count);
        System.out.println("Number of odd elements: " + odd);
    }
}
