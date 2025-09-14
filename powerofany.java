import java.util.Scanner;

public class powerofany {
    public static Boolean ispower(int n, int k){
        if(n<=0){
            return false;
        }
        while(n%k==0){
            n/=k;
        }
        return n==1;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number");
        int n = sc.nextInt();
        System.out.println("Enter the Power Of:");
        int k = sc.nextInt();
        System.out.println(ispower(n, k));
        }
    }
