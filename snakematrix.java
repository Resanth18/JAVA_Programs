import java.util.Scanner;

public class snakematrix {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no of Row");
        int n = sc.nextInt();
        System.err.println("Enter no of Coloumn");
        int m = sc.nextInt();
        System.out.println("Enter Values");
        int [][] arr = new int [n] [m];
        for(int i = 0; i<n; i++){
            for(int j =0; j<m; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        for(int i = 0; i<n; i++){
            if(i%2==0){
                for(int j =0; j<m; j++){
                    System.out.print(arr[i][j] + " ");
                }
            } else {
            for(int j =m-1; j>=0; j--){
                System.out.print(arr[i][j] + " "); }

    }
}
    }
}