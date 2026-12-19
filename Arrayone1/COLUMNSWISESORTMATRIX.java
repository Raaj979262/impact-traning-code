package Arrayone1;

public class COLUMNSWISESORTMATRIX {
    static void solve(int[][] arr){
        int cols = arr[0].length;
        int rows= arr.length;
        for(int col=0;col<cols;col++){
            int[] temp= new int[rows];
            for(int row =0;row<rows;row++){
                temp[row] = arr[row][col];
            }
            java.util.Arrays.sort(temp);
            for(int row=0;row<rows;row++){
                arr[row][col] =temp[row];
            }

        }
    }
    public static void main(String[] args) {
        int[][] mat = { {1, 6, 10}, {8, 5, 9}, {9, 4, 15}, {7, 3, 60} };
        solve(mat);
        for(int[] row : mat ){
            System.out.println(java.util.Arrays.toString(row));

        }        
    
    }

    
}
