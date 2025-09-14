import java.util.Scanner;

public class rowmin1s {
    public void min(int n, int m, int [][] arr){
        int min = m;
        int minrow = -1;
        for(int i = 0; i<n; i++){
            int count = 0;
            for(int j = 0; j<m; j++){
               if(arr[i][j] == 1){
                count++;
               }
            }
            if(count < min || minrow == -1){
                min = count;
                minrow = i;
            }
        } 
        System.out.println("Min No of 1s is" + min);
        System.out.println("Min Row is:" + minrow);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Rows");
        int n = sc.nextInt();
        System.out.println("Enter Cols");
        int m = sc.nextInt();
        System.out.println("Enter values");
        int [][] arr = new int [n][m];
        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                int val;
                while (true) {
                    val = sc.nextInt();
                    if(val == 0 || val == 1){
                        arr[i][j] = val;
                        break;
                    }
                    else {
                        System.out.print("Invalid");
                    }
                    
                }}
            }
            rowmin1s obj = new rowmin1s();
            obj.min(n, m , arr);
        }
    }


