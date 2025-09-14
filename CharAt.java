import java.util.Scanner;
public class CharAt {
    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        String n = sc.nextLine();
        int k = n.length();
        for(int i=0;i<=k;i+=2){
            System.out.print(n.charAt(i));

        }

    }
}
