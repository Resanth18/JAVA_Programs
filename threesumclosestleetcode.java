import java.util.Arrays;
import java.util.Scanner;

public class threesumclosestleetcode {
    public static void threesum(int n, int arr[], Scanner sc){
        System.out.println("Enter Target:");
        int target = sc.nextInt();
        int close = arr[0] + arr[1] + arr[2];
        int triplet[] = {arr[0] , arr[1], arr[2]};
        Arrays.sort(arr);
        for(int i =0; i<n-2;i++){
            if(i>0 && arr[i] == arr[i-1]){
                continue;
            }
            int j = i+1;
            int k = n-1;
            while(j<k){
                int sum = arr[i] + arr[j] + arr[k];
                if(Math.abs(sum-target) < Math.abs(close-target)){
                    close = sum;
                    triplet = new int[]{arr[i], arr[j], arr[k]};
                }
                if(sum<target){
                    j++;
                } else if(sum>target){
                    k--;
                } else {
                    System.out.println(sum);
                    System.out.println("[" + arr[i] +","+ arr[j]+ "," + arr[k] + "]");
                }
            }
        }
        System.out.println(close);
        System.out.println("[" + triplet[0] +","+ triplet[1]+ "," + triplet[2] + "]");
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i =0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        threesum(n, arr, sc);
    }
}
