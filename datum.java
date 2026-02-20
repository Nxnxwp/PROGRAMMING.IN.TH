
import java.util.Scanner;

public class datum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int d = sc.nextInt(), m = sc.nextInt(), days = 0;

        String[] day = {"Wednesday", "Thursday", "Friday", "Saturday", "Sunday", "Monday", "Tuesday"};
        int[] daytin = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        days += d;
        for(int i = 1; i < m; i++){
            days += daytin[i];
        }
        System.out.println(day[days % 7]);
    }
}
