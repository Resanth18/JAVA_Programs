import java.util.Scanner;

public class countvowels {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String k = sc.nextLine();
        String n = k.toLowerCase();
        int count =0;
        for(int i = n.length()-1 ; i>=0; i--){
            char sh = n.charAt(i);
            if(sh== 'a' || sh == 'e' || sh == 'i' || sh =='o' || sh== 'u') {
                count++;
            }
        }
        System.out.println(count);
    }
}
