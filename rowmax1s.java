import java.util.Scanner;

public class rowmax1s {
    public static void max(int n, int m, int [][] arr){
        int max = 0;
        int maxrow = -1;
        for(int i = 0;  i<n; i++){
            int count = 0;
            for(int j = 0; j<m; j++){
                if(arr[i][j] == 1){
                    count++;
                }
            }
            if(count > max || maxrow == -1){
                max = count;
                maxrow = i;
            }
        }
        System.out.println("Max no 0f 1 is:" + " " + max);
        System.out.println("Max no 0f 1 row is:" + " " + maxrow);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Rows");
        int n = sc.nextInt();
        System.out.println("Enter Cols");
        int m = sc.nextInt();
        System.out.println("Enter Elements");
        int [] [] arr = new int [n][m];
        for(int i = 0; i<n; i++){
            for(int j =0; j<m; j++){
                int val;
                while (true) { 
                    val = sc.nextInt();
                    if(val == 0 || val == 1){
                        arr[i][j] = val;
                        break;
                    }
                    else{
                        System.err.println("Invalid");
                    }
                }
            }
        }
        max(m, m, arr);

    }
}
