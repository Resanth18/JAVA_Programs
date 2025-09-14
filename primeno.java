import java.util.Scanner;

public class primeno {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no: ");
        int a = sc.nextInt();
        for(int i = 2; i<a; i++){
            if(a%i==0){
                System.out.print("False");
            } else {
                System.out.print("True");
            }
        }
  
    }
}   
