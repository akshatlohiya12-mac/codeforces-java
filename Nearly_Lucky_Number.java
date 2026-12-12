import java.util.*;
public class Nearly_Lucky_Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int count = 0;
        for(int i = 0; i<s.length(); i++) {
            char c = s.charAt(i);
            if(c=='4' || c=='7') {
                count++;
            }
        }
        if(count==4 || count==7) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
