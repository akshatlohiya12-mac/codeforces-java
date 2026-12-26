import java.util.*;
public class Magnets {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int prev = sc.nextInt();
        int groups = 1;
        for(int i = 1; i < n; i++) {
            int curr = sc.nextInt();
            if(curr != prev) {
                groups++;
                prev = curr;
            }
        }
        System.out.println(groups);
    }
}
