import java.util.Arrays;
import java.util.Scanner;

public class foursumleetcode {

    public static void foursum(int n, int arr[]){
        int target =0;
        Arrays.sort(arr);
        for(int i =0; i<n-3; i++){
            if(i>0 && arr[i] == arr[i-1]){
            continue;}
            for(int j =i+1; j<n-2; j++){
                if(j<i+1 && arr[j] == arr[j-1]){
                continue;}
            int k = j+1;
            int l = n-1;
            while(k<l){
                long sums = (long) arr[i] + arr[j] + arr[k] + arr[l]; 
                if(sums == target){
                    System.out.print("[" + arr[i] + "," + arr[j]+ "," + arr[k] + "," + arr[l] + "]");
                while(k<l && arr[k]==arr[k+1]){
                    k++;
                }
                while(k<l && arr[l]==arr[l-1]){
                    l--;
            }
            k++;
            l--;
            } 
            else if(sums<target){
                        k++;
                    }
            else{
                        l--;
                    }
        }
    }
}
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i =0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        foursum(n,arr);
    }
}
