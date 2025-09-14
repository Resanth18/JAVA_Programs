import java.util.Scanner;

public class palindromestring {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String ans = "";
        for(int i = a.length()-1; i>=0; i--){
            ans += a.charAt(i);
        }
        if(a.equals(ans)){
            System.out.print("Yes");
        } else { 
            System.out.print("No");
        }
    }   
}
