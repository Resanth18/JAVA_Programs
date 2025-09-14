import java.util.Scanner;

public class multidimensionalarray {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total size");
        int n = sc.nextInt();
        System.out.print("Enter Elements");
        int m = sc.nextInt();
        int num [][] = new int [n][m];
        for (int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                num[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                System.out.print(num[i][j] + " ");
            }
            System.out.println();
        }

}
}
