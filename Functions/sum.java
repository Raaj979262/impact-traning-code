public class sum {
    int printSum(int a, int b){
        int sum = a + b;
        System.out.println(sum);
        return sum;
    }
    static int changeValue(int num){
        num = num * 10;
        return num;
    }
    static void modifyValue(int a, int b){
        a = a+10;
        b = b+10;
        System.out.println("Inside the function: " + a + " " + b);
    }
    public static void main(String[]args){
        int a = 10;
        int b=20;
        System.out.println("Before execution of the function: " + a + " " + b);
        modifyValue(a, b);
        System.out.println("After execution of the function: " + a + " " + b);

    }
    
}




// int [ arr1];
//     arr1=new int[3];
//     arr1[1]=10;
//     arr1[2]=20;
//     arr1[3]=30;
//     int[] arr2=arr1;
// ]
