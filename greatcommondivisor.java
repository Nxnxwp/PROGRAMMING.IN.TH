
import java.util.Scanner;

public class greatcommondivisor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int gcd = 1;
        if(a == 0 || b == 0) return;


        for(int i = 1; i <= a; i++){ //check all number use more runtime
            if(a % i == 0 && b % i == 0){
                gcd = i;
            }
        }
        System.out.println(gcd);


        // while(b != 0){
        //     int temp = b;
        //     b = a % b;
        //     a = temp;
        // }
        // System.out.println(a);
    }
}
