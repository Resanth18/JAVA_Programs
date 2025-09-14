import java.util.Scanner;

public class missingdigitsfour {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum =0;
        int target = 15;
        int [] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        for(int i=0; i<n; i++){
            sum += arr[i];
        }
        if(sum!=target){
            sum = target-sum;
            System.out.println(sum);
        } else {
            System.out.println("Nothing");
        }
    }
}
