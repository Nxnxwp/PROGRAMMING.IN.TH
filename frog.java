
import java.util.Scanner;

public class frog {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();

        if(x > y){
            System.out.println(2);
        } else if(y % x == 0){
            System.out.println(y / x);
        } else if (y % x != 0){
            System.out.println((y / x) + 1);
        }
    }
}
