import java.util.Scanner;

public class armstrong {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        int temp = t;
        int count =0;
        int sum =0;
        int n =t;
        while(n>0){
            n/=10;
            ++count;
        }
        while(temp>0){
            int a = temp%10;
            int b = (int)Math.pow(a, count);
            sum += b;
            temp /=10;
            
        }
        if(sum==t){
            System.out.println(sum + " " + "YES");
        }
        else{
            System.out.println("No");
        }
        
    }
}
