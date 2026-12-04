import java.util.*;
public class Word_Capitalization {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String ans = Character.toUpperCase(s.charAt(0)) + s.substring(1);
        System.out.println(ans);
    }
}
