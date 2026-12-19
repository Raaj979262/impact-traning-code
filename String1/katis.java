// package String;
// import java.util.*;
// public class katis {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         String s = sc.nextLine();
        
//         String[] parts = s.split("-");
//         StringBuilder res = new StringBuilder();
        
//         for (String word : parts) {
//             res.append(Character.toUpperCase(word.charAt(0)));
//         }
//         System.out.println(res.toString());
//     }
    
// }
package String1;
public class katis{
    public static void main(String[] args) {
        String str="Knuth-Morris-Pratt";
        String ans ="";
        for(int i=0;i<str.length();i++){
            if(i==0||str.charAt(i-1)=='-'){
                ans+=(str.charAt(i));
            }

        }
        System.out.println(ans);

    }
}
