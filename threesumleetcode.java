
import java.util.Scanner;

public class threesumleetcode {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size Of Array");
        int n = sc.nextInt();
        System.out.println("Enter elements of Array");
        int arr[] = new int[n];
        for(int i =0; i<n ;i++){
            arr[i] = sc.nextInt();
        }
        threesumleetcode obj = new threesumleetcode();
        System.out.println(obj.sums(n,arr));
    }
public boolean sums(int n, int arr[]){
for(int i = 0; i < n - 2; i++){
        if(i > 0 && arr[i] == arr[i-1]) continue;
        for(int j = i + 1; j < n -1; j++){
            if(j > i + 1 && arr[j] == arr[j-1]) continue;
            for(int k = j + 1; k < n; k++){
                if(k > j + 1 && arr[k] == arr[k-1]) continue;
                int sum = arr[i]+arr[j]+arr[k];
                if(sum==0){
                    System.out.print("Triplet" + " " + arr[i] + " " + arr[j] + " " + arr[k] + " ");
                    return true;
                }
        }
    }

} return false;
} 

 }
