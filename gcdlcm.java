import java.util.*;
public class gcdlcm {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int i = sc.nextInt();
        int j = sc.nextInt();
        int ans = 1;
        int min = Math.min(i, j);
        for(int k=1; k<=min; k++){
            if(i%k==0 && j%k==0){
                ans=k;
            }

        }
        System.out.print(ans);

    }
    
}
