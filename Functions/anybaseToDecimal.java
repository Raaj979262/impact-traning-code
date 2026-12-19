import java.util.*;

public class anybaseToDecimal {
    // Convert single character to integer value
    public static int characterToInteger(char ch) {
        if(ch >= '0' && ch <= '9'){
            return ch - '0';
        } else {
            return ch - 'A' + 10; // For A-F etc.
        }
    }

    // Convert whole number (string) from given base to decimal
    public static int convert(String num, int base) {
        int result = 0;
        int power = 1; // base^0 initially

        // Traverse from rightmost digit
        for(int i = num.length() - 1; i >= 0; i--){
            int digit = characterToInteger(num.charAt(i));
            result += digit * power;
            power *= base;
        }
        return result;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        String num = sc.nextLine();

        System.out.print("Enter base: ");
        int base = sc.nextInt();

        int decimalValue = convert(num, base);
        System.out.println("Decimal value = " + decimalValue);

        sc.close();
    }
    
}
