
import java.util.Scanner;

public class minmax {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int am = sc.nextInt();

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        if (am >= 1 && am <= 1000){
            for (int i = 0; i < am; i++){
                int num = sc.nextInt();
                if (num < min) min = num;
                if (num > max) max = num;
            }
            System.out.println(min + "\n" + max);
        }
    }
}
