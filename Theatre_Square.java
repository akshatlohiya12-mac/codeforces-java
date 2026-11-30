import java.util.Scanner;
public class Theatre_Square {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int m = scanner.nextInt();
        int n = scanner.nextInt();
        int a = scanner.nextInt();
        long result = (long) Math.ceil((double) m / a) * (long) Math.ceil((double) n / a);
        System.out.println(result);
    }
}
