import java.util.Scanner;
public class midele {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size of Araay");
        int n = sc.nextInt();
        System.out.println("Enter Elements");
        int arr[] = new int[n];
        for(int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        
            int first = 0;
            int last = n-1;
            int mid = (first+last)/2;
            System.out.println(arr[mid]);
        
    }
}
