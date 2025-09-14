import java.util.Scanner;

public class magicsquare {
    public static boolean ismagic(int n, int m, int[][]arr){
        boolean [] sol = new boolean[n*n+1];

        for(int i =0; i<n; i++){
            for(int j = 0; j<m; j++){
                int val = arr[i][j];
                if(val<0 || val > n*n || sol[val]){
                    return false;
                }
                sol[val] =  true;
            }
        }
        int magic = n*(n*n+1)/2;
        for(int i = 0; i<n; i++){
            int sum = 0;
            int num = 0;
            for(int j = 0; j<m; j++){
                sum += arr[i][j];
                num += arr[j][i];
            }
            if(sum != magic || num!= magic){
                return false;
            }
        } int dia1 = 0, dia2 =0;
        for(int i = 0;  i<n; i++){
            dia1 += arr[i][i];
            dia2 += arr[i][n-1-i];
        }
        if(dia1 != magic || dia2 != magic){
            return false;
        }
        return true; }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Row");
        int n = sc.nextInt();
        System.out.println("Enter Cols");
        int m = sc.nextInt();
        System.out.println("Enter Elements");
        int [][] arr = new int[n][m];
        for(int i =0; i<n; i++){
            for(int j = 0;  j<m; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        if(ismagic(n,m,arr)){
            System.out.println("It's a Magic Square");
        }
        else {
            System.out.println("Not a Magic Sqaure");
        }
            
    }
}
