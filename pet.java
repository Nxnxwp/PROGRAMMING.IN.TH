
import java.util.*;

public class pet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            int[][] point = new int[5][4];
            ArrayList<Integer> result = new ArrayList<>();
        for(int i = 0; i < point.length; i++){
            for(int j = 0; j < point[0].length; j++){
                point[i][j] = sc.nextInt();
            }
        }
        for(int i = 0; i < point.length; i++){
            int sum = 0;
            for(int j = 0; j < point[0].length; j++){
                sum += point[i][j];
            }
            result.add(sum);
        }
        int max = Collections.max(result);
        System.out.println((result.indexOf(max) + 1) + " " + max);
    }
}