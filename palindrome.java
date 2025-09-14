import java.util.Scanner;

public class palindrome {
    public boolean ispalindrome(int x){
        if(x<0){
        return false;
        }

        int n = x;
        int rev = 0;
        while (x!=0){
            int d = x%10;
            rev = rev*10 + d;
            x = x/10;
        }
        return n == rev;

    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number");
        int x = sc.nextInt();
        palindrome obj = new palindrome();
        System.out.println(obj.ispalindrome(x));
    }
}
