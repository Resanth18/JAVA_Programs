import java.util.Arrays;
import java.util.Scanner;

public class nuniqueintsumtozeroleetcode {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] nums = new int[n];
        nums[0] = -(n*(n-1))/2;
        for(int i =1; i<n; i++){
            nums[i] = i;
        }
            System.out.println(Arrays.toString(nums)); 
    }
}
