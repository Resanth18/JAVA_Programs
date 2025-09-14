import java.util.Scanner;

public class twosumleetcode {
    public static void istarget(int [] arr, int n, Scanner sc){
        System.out.println("Enter Target");
        int target = sc.nextInt();
        for(int i = 0; i<n; i++){
            for(int j=i-1; j>=0; j--){
                if(arr[i] + arr[j] == target){
                    System.out.println("[" + arr[i]+ "," + arr[j] + "]");
                }
            }
        }
        System.out.println("Poda Deii");
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size");
        int n = sc.nextInt();
        System.out.println("Enter Elements");
        int arr[] = new int[n];
        for(int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        istarget(arr, n, sc);
    }
}
