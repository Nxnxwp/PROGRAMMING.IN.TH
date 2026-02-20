
import java.util.Scanner;

public class modulo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        int[] modu = new int[42];
        for (int i = 0; i < 10; i++) {
            int num = sc.nextInt();
            if(num > 1000) return;
            int remain = num % 42;
            if (modu[remain] == 0){
                modu[remain] = 1;
                count++;
            }
        }
        System.out.println(count);
    }
}
