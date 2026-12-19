package String1;
public class builder {
    public static void main(String[] args){
        StringBuilder sb = new  StringBuilder("I LOVE INDIA");
        System.out.println(sb.length());
        System.out.println(sb.charAt(0));
        System.out.println(sb.append("aa"));
        System.out.println(sb.deleteCharAt(4));
        System.out.println(sb.delete(0,4));
        System.out.println(sb.insert(0, "hello"));
        sb.setCharAt(0,'k');
        System.out.println(sb);
        System.out.println(sb.indexOf("INDIA"));

    }
    
}