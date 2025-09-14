import java.util.Scanner;
class nnos{
    public static void main(String args[]) {
        try (Scanner sc = new Scanner(System.in)) {
            int bk = sc.nextInt();
            int sum = 0;
            for(int i=1; i<=bk; i++){
                sum = sum+i; }
            System.out.println(sum);
            int d = sc.nextInt();
            int n = sc.nextInt();
            int s = d-(n%7);
            if (s < 0){
                System.out.print(s+7);
            }
            else {
                System.out.print(s);
            }

        }
        
    }
}