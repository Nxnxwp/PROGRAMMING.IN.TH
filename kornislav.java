
import java.util.*;

public class kornislav {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int[] num = {a,b,c,d};
        
        Arrays.sort(num);
        int width = num[0];
        int lenght = num[2];
        int area = width * lenght;

        System.out.println(area);
    }
}