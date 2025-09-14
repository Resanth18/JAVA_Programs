import java.util.Scanner;

public class Stringarr {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number of String");
        int n = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter String");
        String arr[] = new String[10];
        for(int i =0; i<n; i++){
            arr[i] = sc.nextLine();
        }
        for(int i = 0; i<n; i++){
            System.out.println(arr[i]);
        }
        System.out.println(" ");
    }
}
