
import java.util.Scanner;

public class grading {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a >= 0 | a <= 30) { // | is &
            if (b >= 0 | b <= 30) {
                if (c >= 0 | c <= 40) {
                    int Ans = a + b + c;

                    if (Ans >= 80 && Ans <= 100) {
                        System.out.println("A");
                    } else if (Ans >= 75 && Ans <= 79) {
                        System.out.println("B+");
                    } else if (Ans >= 70 && Ans <= 74) {
                        System.out.println("B");
                    } else if (Ans >= 65 && Ans <= 69) {
                        System.out.println("C+");
                    } else if (Ans >= 60 && Ans <= 64) {
                        System.out.println("C");
                    } else if (Ans >= 55 && Ans <= 59) {
                        System.out.println("D+");
                    } else if (Ans >= 50 && Ans <= 54) {
                        System.out.println("D");
                    } else if (Ans >= 0 && Ans <= 49) {
                        System.out.println("F");
                    }
                }
            }
        }
    }
}
