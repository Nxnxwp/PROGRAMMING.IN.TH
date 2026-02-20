
import java.util.Scanner;

public class kemija {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();

        for(int i = 0; i < text.length(); i++){
            char ch = text.charAt(i);

            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                i += 2;
            }
            System.out.print(ch);
        }
    }
}
