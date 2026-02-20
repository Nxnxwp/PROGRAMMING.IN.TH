
import java.util.Scanner;

public class okviri {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String word = scan.nextLine();
        int n = word.length();

        //First Line
        System.out.print(".");
        for (int i = 1; i < n + 1; i++) {
            if (i % 3 == 0) {
                System.out.print(".*..");
            } else {
                System.out.print(".#..");
            }
        }
        System.out.println();

        //Second Line
        System.out.print(".");
        for (int i = 1; i < n + 1; i++) {
            if (i % 3 == 0) {
                System.out.print("*.*.");
            } else {
                System.out.print("#.#.");
            }
        }
        System.out.println();

        //Third Line
        System.out.print("#.");
        for (int i = 1; i < n + 1; i++) {
            if (i == n) {
                if (i % 3 == 0) {
                    System.out.print(word.charAt(i - 1) + ".*");
                } else {
                    System.out.print(word.charAt(i - 1) + ".#");
                }
            } else {
                if (i % 3 == 2 || i % 3 == 0) {
                    System.out.print(word.charAt(i - 1) + ".*.");
                } else {
                    System.out.print(word.charAt(i - 1) + ".#.");
                }
            }
        }
        System.out.println();

        //Forth Line
        System.out.print(".");
        for (int i = 1; i < n + 1; i++) {
            if (i % 3 == 0) {
                System.out.print("*.*.");
            } else {
                System.out.print("#.#.");
            }
            System.out.println();

        // Fifth Line
            System.out.print(".");
        }
        for (int i = 1; i < n + 1; i++) {
            if (i % 3 == 0) {
                System.out.print(".*..");
            } else {
                System.out.println(".#..");
            }
        }
    }
}
