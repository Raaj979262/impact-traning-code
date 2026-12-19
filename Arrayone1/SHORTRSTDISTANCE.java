package Arrayone1;

import java.util.Scanner; 

public class SHORTRSTDISTANCE {
    static int FindMinDistance(int[] arr){
        int minDistance=Integer.MAX_VALUE;
        int index=-1;
        for(int i =0;i<arr.length;i++){
            if(arr[i]%2==0){
                if(index!=-1){
                    int dist = i-index;
                    minDistance=Math.min(minDistance,dist);
                }
                index=i;
            }
        }
        if(minDistance==Integer.MIN_VALUE) return -1;
        return minDistance;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] arr;
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        arr = new int[n];
        sc.close();
        for(int i=0;i<=n-1;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(FindMinDistance(arr));
    }
}

