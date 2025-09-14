import java.util.Scanner;

public class lenofarr {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size:");
        int n = sc.nextInt();
        System.out.println("Enter elements");
        int arr[] = new int[n];
        int len =0;
        for(int i =0; i<n; i++){
            arr[i] =sc.nextInt();
            len = arr.length; //(use len++)
        }
        System.out.println(len);
    }
}
