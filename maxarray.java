import java.util.Scanner;

public class maxarray {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size");
        int n = sc.nextInt();
        int a[] = new int [n];
        for(int i =0; i<n; i++){
            a[i] = sc.nextInt();

            }
        int max = a[0];
        for(int k =1; k<n; k++){
            if(a[k] > max){
                max = a[k];
            }
        }
        System.out.print(max);
        }

    }
