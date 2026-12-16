import java.util.*;
public class Translation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String t = sc.next();
        String n = new StringBuilder(s).reverse().toString();
        if(n.equals(t)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}