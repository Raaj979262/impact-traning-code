package Arrayone1;
import java.util.Scanner;
public class WITHOUTLOOP {
    static boolean tens(int n){
    
        if(n>10){
            return true;
        }else{
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n =sc.nextInt();
        System.out.println(tens(n));  

    }
    
}
