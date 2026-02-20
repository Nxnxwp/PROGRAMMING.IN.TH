
import java.util.Scanner;

public class characterChecker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String b = a;

        if(a.equals(b.toUpperCase())) System.out.println("All Capital Letter");
        else if(a.equals(b.toLowerCase())) System.out.println("All Small Letter");
        else System.out.println("Mix");
    }
}