import java.util.Scanner;

public class repetation {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Charecter:");
        String a = sc.nextLine();
        for(int i=0; i<=n; i++){
            System.out.println(a);
        }
    }
}