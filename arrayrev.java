import java.util.Scanner;
public class arrayrev {
    public void reverse(int n, int [] arr, Scanner sc){
        for(int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        for(int i = n-1; i>=0; i--){
            System.out.println(arr[i]); 
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Araay Size:");
        int n = sc.nextInt();
        System.out.println("Enter Elements:");
        int arr [] = new int [n];
        arrayrev obj = new arrayrev();
        obj.reverse(n, arr, sc);
    }

}
