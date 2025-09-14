import java.util.Scanner;

public class matrixsumarr {
    public void sumrow(int n, int m, int[][] arr, Scanner sc){
        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                System.out.println(arr[i][j] + " ");
            }
        } 
        System.out.println("Sum of Rows");
        for(int j = 0; j<m; j++){
            int sum = 0; // jus swap i and j if row/clm asked
            for(int i = 0; i<m; i++){
                sum += arr[i][j];
            }
            System.out.print(sum + " ");
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter No Of Elements");
        int n = sc.nextInt();
        int m = sc.nextInt();
        System.out.println("Enter Elements");
        int[][]arr = new int [n][m];
        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        matrixsumarr obj = new matrixsumarr();
        obj.sumrow(n, m, arr, sc);
    }
}
