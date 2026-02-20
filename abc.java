
import java.util.Scanner;

public class abc {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[] nums = new int[3];
        for(int i = 0; i < nums.length; i++){
            nums[i] = scan.nextInt();
        }
        scan.nextLine();
        String s = scan.nextLine();
        char[] chars = s.toCharArray();
        int min = nums[0], max = nums[0];
        int sum = 0;
        for (int i = 0; i < nums.length; i++){
            if (nums[i] < min){
                min = nums[i];
            }else if (nums[i] > max){
                max = nums[i];
            }
            sum = sum + nums[i];
        }
        int mid = sum - max - min;
        for (int i = 0; i< chars.length; i++){
            if (chars[i] == 'A'){
                System.out.print(min + " ");
            } else if (chars[i] == 'B'){
                System.out.print(mid + " ");
            }else if (chars[i] == 'C')
            System.out.print(max + " ");
        }
    }
}