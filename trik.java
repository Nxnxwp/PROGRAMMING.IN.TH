import java.util.Scanner;

public class trik {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();

        String a = "1", b = "2", c = "3";

        for (int i = 0; i < input.length(); i++) {
            char move = input.charAt(i);
            if ("ABC".indexOf(move) == -1) return; // ignore invalid input

            if (move == 'A') {
                String temp = a;
                a = b;
                b = temp;
            } else if (move == 'B') {
                String temp = b;
                b = c;
                c = temp;
            } else if (move == 'C') {
                String temp = a;
                a = c;
                c = temp;
            }
        }

        if (a.equals("1")) System.out.println("1");
        else if (b.equals("1")) System.out.println("2");
        else if (c.equals("1")) System.out.println("3");
    }
}
