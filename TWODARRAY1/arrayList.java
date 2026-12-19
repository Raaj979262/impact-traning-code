package TWODARRAY1;
import java.util.ArrayList;

// import java.util.ArrayList;

public class arrayList {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<> (5);

        list.add(10);
        list.add(23);
        list.add(44);
        list.add(45);
        list.add(54);
        list.add(543);
        // System.out.println(list);
        list.remove(4);
        System.out.println(list);
        list.set(0,10);
        System.out.println(list);
    }

}
