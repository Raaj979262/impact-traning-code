package Arrayone1;
import java.util.*;
public class ODDEVEN {
    public static void main(String[] args) {
        int[] arr;
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        arr = new int[n];
        sc.close();
        for(int i=0;i<=n-1;i++){
            arr[i]=sc.nextInt();


        }
        sc.close();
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