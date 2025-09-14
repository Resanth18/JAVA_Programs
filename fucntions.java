import java.util.Scanner;

public class fucntions {

    public void multiply(int x, int y){
        System.out.println(x*y);

    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        System.out.println("Multiplication has been done successfully");
        fucntions obj = new fucntions();
        obj.multiply(x, y);
    }
}

