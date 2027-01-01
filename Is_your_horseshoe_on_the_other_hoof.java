import java.util.*;
public class Is_your_horseshoe_on_the_other_hoof{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        Set<Integer> s = new HashSet<>();
        s.add(a);
        s.add(b);
        s.add(c);
        s.add(d);
        System.out.println(4-s.size());
    }
}