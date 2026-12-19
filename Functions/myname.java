import java.util.*;
public class myname {
    //public static void printMyName(String name, String title , int age){
      //  System.out.println(name +" " +title+" " +age);
        //return;
        //public static int CalculateSum(int a, int b){
          //  int sum = a+b;
            //return sum;

            public static int Table(int a, int b){
                
                return a*b;
            }
    public static void main (String args[]){
        Scanner sc =new Scanner(System.in);
        //String name= sc.next();
        //String title= sc.next();
        //int age = sc.nextInt();
        //printMyName(name , title, age);//call kiya fuction ko

        //int a = sc.nextInt();
        //int b = sc.nextInt();
        //int sum = CalculateSum(a,b);
        //System.out.println("Sum of 2 no.= "+sum);



        sc.close();
        int a =sc.nextInt();
        int b =sc.nextInt();
        System.out.println(Table(a, b));
    }
    
}
