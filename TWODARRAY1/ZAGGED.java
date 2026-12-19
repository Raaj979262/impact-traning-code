package TWODARRAY1;

public class ZAGGED{
    public static void main(String[] args){
        //Scanner sc =new Scanner(System.in);
        
        int [][] arr2 = {{1,2,3},
                         {4,5,6},
                          {7,8,9},
                         {10,11,12}};
    
    int rows=arr2.length;
    
    int cols = arr2[0].length;
    
    for(int i=0;i<rows;i++){
        if(i%2==0){
            for(int j=0; j<cols;j++){
                System.out.print(arr2[i][j] + " ");   
            }
        }
        else{
            for(int j=cols-1;j>=0;j--){
                System.out.print(arr2[i][j]+" ");
            }
        }
        }
    }

}