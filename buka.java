import java.math.BigInteger;
import java.util.Scanner;

public class buka {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BigInteger a = new BigInteger(sc.next());
        sc.nextLine();
        String oper = sc.nextLine();
        BigInteger b = new BigInteger(sc.next());
        if (oper.equals("+")) {
            System.out.println(a.add(b));
        }
        else if (oper.equals("*")) {
            System.out.println(a.multiply(b));
        }
        sc.close();
    }
}