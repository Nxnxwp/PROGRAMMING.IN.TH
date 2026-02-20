
import java.util.Scanner;

public class skocimis {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int game = Math.max(a - b, c - b) - 1; //Find the biggest gap between a and c
        System.out.println(game);
    }
}
