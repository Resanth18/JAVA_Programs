import java.util.Scanner;

public class arraydemo {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size");
        int n = sc.nextInt();
        System.out.println("Enter elements");
        int num [] = new int[n];
        for(int i = 0; i<n; i++){
            num[i] = sc.nextInt();
        }
        for(int i =0; i<n-1;i++){
            System.out.print(num[i] + " ");
        }
    }
}
