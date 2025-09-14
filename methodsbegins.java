import java.util.Scanner;

public class methodsbegins {
    public int sum(int x, int y){
        return x+y;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        methodsbegins obj = new methodsbegins();
        int a = obj.sum(x, y);
        System.out.println(a);
    }
    

    
}