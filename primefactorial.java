import java.util.Scanner;

public class primefactorial {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String k = "";
        for(int i =2; i<=n; i++){
            while(n%i==0){
            k +=i+ " ";
            n /= i;
        }
        
           
        }  
        System.out.print( k);
    }

}
