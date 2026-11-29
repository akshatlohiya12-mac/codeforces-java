import java.util.Scanner;
public class Beautiful_Matrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        for(int i=0; i<5; i++){
            for(int j=0; j<5; j++){
                int a = sc.nextInt();
                if(a==1){
                    sum = Math.abs(i-2) + Math.abs(j-2);
                    System.out.println(sum);
                }
            }
        }
    }
}
