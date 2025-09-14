import java.util.Scanner;
class naturalnumbers{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int bk = sc.nextInt();
        int sum = 0;
        for(int i=1; i<=bk; i++){
            sum = sum+i; }
        System.out.println(sum);
        
    }
}