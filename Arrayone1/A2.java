package Arrayone1;

import java.util.Scanner; 
public class A2 {
    static String Name(String name){
        return name +" Is super hero";


    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter your name :");
        String A = sc.next();
        System.out.println(Name(A));
        
        
    } 
  

}
