import java.util.Arrays;
import java.util.Scanner;

public class merge2arrays {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size of Array A");
        int n = sc.nextInt();
        System.out.println("Enter Size of Array B");
        int m = sc.nextInt();
        int [] a = new int[n];
        int [] b = new int[m];
        System.out.println("Enter Elements of Arr A");
        for(int i =0; i<n; i++){
            a[i] = sc.nextInt();
        }
        System.out.println("Enter Elements of Arr B");
        for(int i = 0; i<m; i++){
            b[i] = sc.nextInt();
        }
        int [] c = new int[a.length + b.length];
        for(int i =0; i<a.length;i++){
            c[i] = a[i];
        }
        for(int i = 0; i<b.length; i++){
            c[i + a.length] = b[i];
        }
        for(int i = 0; i<c.length; i++){
            for(int j = i+1; j<c.length; j++){
                if(c[i] > c[j]){
                    int temp = c[j];
                    c[j] = c[i];
                    c[i] = temp; 
                }
            }
        }
        System.out.println(Arrays.toString(c));
        double med = 0;
        int r = c.length;
        for(int i = 0; i<r; i++){
            int first = 0;
            int last = n-1;
            if(n%2==0){
                med = (c[r/2-1] + c[r /2])/2.0;
            }
            else{
                med = c[r/2];
            }
        }
        System.out.println(med);
    }
}
