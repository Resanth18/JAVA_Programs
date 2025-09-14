import java.util.Scanner;

public class greaterhalf {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = n/100;
        int b = n%100;
        if(a>b){
            System.out.println(a);
        } else{
            System.err.println(b);
        }
    }
}
