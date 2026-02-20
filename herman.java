
import java.util.Scanner;

public class herman {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        double radius = scan.nextDouble();

        double a = Math.PI * Math.pow(radius, 2);

        double b = (Math.pow(radius * 2, 2)) / 2.0;
        System.out.printf("%.6f", a);
        System.out.println();
        System.out.printf("%.6f", b);
    }
}
