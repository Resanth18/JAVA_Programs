import java.util.Scanner;

public class sumofarr {
    public void sum(int n, int arr[], Scanner sc){
        for(int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
            
        }
        int sums = 0;
        for(int i = 0; i<n; i++){
            sums+=arr[i];
        }
        System.out.println("Sum of Array"+ " " + sums);
        System.out.println("Average of Array" +" "+ sums/n);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size");
        int n = sc.nextInt();
        System.out.println("Enter elements");
        int arr[] = new int [n];
        sumofarr obj = new sumofarr();
        obj.sum(n, arr, sc);
    }
}
