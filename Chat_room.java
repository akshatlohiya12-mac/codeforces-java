import java.util.*;

public class Chat_room {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String target = "hello";
        int j = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == target.charAt(j)) {
                j++;
                if (j == target.length()) {
                    break;
                }
            }
        }

        System.out.println(j == target.length() ? "YES" : "NO");
    }
}
