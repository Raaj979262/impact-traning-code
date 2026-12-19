package Arrayone1;

import java.util.Scanner;

public class REVERSE {
    static void main (int [] arr){
        // for(int i = arr.length - 1; i >= 0; i--){
        //     System.out.print(arr[i] + " ");
        // }
        int start = 0;
        int end = arr.length - 1;   
        while(start < end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;  

        
        }
    }
    public static void main(String[] args){
        int[] arr;
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the size of the array: ");    
        int n = sc.nextInt();
        arr = new int[n];
        sc.close();
        for(int i=0;i<=n-1;i++){
            arr[i]=sc.nextInt();    
        }
        main(arr);      
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }   
        
        // int[] arr;
        // Scanner sc= new Scanner(System.in);
        // System.out.println("Enter the size of the array: ");
        // int n = sc.nextInt();
        // arr = new int[n];
    //     for(int i=0;i<=n-1;i++){
    //         arr[i]=sc.nextInt();    
    //     }
    //     sc.close();
    //     main(arr);
    // }
    //  int[] arr = {1, 2, 3, 4, 5};
    // main(arr);  
    // for(int i = 0; i < arr.length; i++){
    //     System.out.print(arr[i] + " ");
    // }
    
}
}
