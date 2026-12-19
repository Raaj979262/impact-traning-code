package Arrayone1;

public class MAXIMUM {
    static  int MaxIndex(int [] arr){
int maxIndex=0;
for(int i=0;i<arr.length;i++){
    if(arr[i]>arr[maxIndex]){
        maxIndex=i;
    }
}
for(int i = 0;i<arr.length;i++){
    if(maxIndex !=  i && arr[maxIndex]<2*arr[i]){
        return -1;
    }
}
return maxIndex;

         
    }
    public static void main(String[] args) {
        int [] arr = {2,3,4,6,7};
        System.out.println(MaxIndex(arr));
    }
}
