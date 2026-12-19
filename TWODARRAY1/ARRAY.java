package TWODARRAY1;
import java.util.Scanner;
public class ARRAY {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        // int [] [] arr;
        // arr =new int [4][4];

        int [][] arr2 = {{1,2,3},{4,5,6}};
        sc.close();
        // int rows= arr2.length;
        // int cols= arr2[0].length;
        // for(int i=0;i<rows;i++){
        //     for(int j=0;j<cols;j++){
        //     System.out.print(arr2[i][j]+" ");

        // }
       //for(int[] rows:arr2){
        // for(int i:rows){
        // System.out.print(i+" ");
        // }

       // System.out.print(java.util.Arrays.toString(rows));
        //  for(int[] rows : arr2){
    
        //     for(int col : rows){
        //         System.out.print(col + " ");
        //     }
        //     System.out.println();
        // }
        for(int[] row : arr2){
            for(int value : row){
                System.out.print(value + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}