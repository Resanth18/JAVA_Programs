import java.util.Scanner;

public class sortedarray {
    public boolean issorted(int n, int [] arr, Scanner sc){
        for(int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        for(int i = 0; i<n-1; i++){
            if(arr[i] > arr[i + 1]){
                return false;
            }
            
        }
        return true;
}
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no of Elements");
        int n = sc.nextInt();
        System.out.println("Enter elements");
        int [] arr = new int [n];
        sortedarray obj = new sortedarray();
        System.out.print(obj.issorted(n, arr, sc));
        }
}
