package TWODARRAY1;
import java.util.Scanner;

public class twoD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        sc.close();
        // Step 1: Size lena
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        
        // Step 2: Array declare karna
        int[][] arr = new int[rows][cols];

        // Step 3: Input lena
        System.out.println("Enter elements of 2D array:");
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                arr[i][j] = sc.nextInt();
            }
        }

        // Step 4: Output print karna
        System.out.println("2D Array is:");
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        // Jagged Array Example
        System.out.println("Jagged Array Input:");
        int[][] arr3 = new int[3][]; // 3 rows, variable columns
        for(int i=0; i<arr3.length; i++){
            System.out.print("Enter size of row " + i + ": ");
            int size = sc.nextInt();
            arr3[i] = new int[size]; // ✅ Corrected: arr3[i], not arr3[0]
        }

        // Input for jagged array
        System.out.println("Enter elements of jagged array:");
        for(int[] row : arr3){
            for(int j=0; j<row.length; j++){
                row[j] = sc.nextInt();
            }
        }

        // Output jagged array
        System.out.println("Jagged Array is:");
        for(int[] row : arr3){
            for(int val : row){
                System.out.print(val + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}

