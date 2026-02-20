
import java.util.Scanner;

public class sevendwarves {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] n = new int[9];
        int sum = 0;
        for(int i = 0; i < 9; i++){
            n[i] = sc.nextInt();
            sum += n[i];
            if(n[i] < 1 && n[i] > 99) return;
        }
        for(int i = 0; i < 9; i++){
            for (int j = i + 1; j < 9; j++){
                if(sum - 100 == n[i] + n[j]){
                    for(int k = 0; k < 9; k++){
                        if(k == i || k == j){
                            continue;
                        }
                        System.out.println(n[k]);
                    }
                }
            }
        }
    }
}
