public class add{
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
        a = a + 10;
        b = b + 10;
        System.out.println("Inside the function: " + a + " " + b);
    }

    static void add(int a, int b){
        System.out.println(a + b);
    }

    public static void main(String[] args){
        // Static method call
        add(10, 20);

        // Non-static method call
        add obj = new add();
        obj.printSum(5, 7);

        // Testing changeValue
        int newVal = changeValue(3);
        System.out.println("Changed value: " + newVal);

        // Testing modifyValue
        modifyValue(10, 20);
    }
}
