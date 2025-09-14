public class pyramid {
    public static void main(String args[]){
        int i = 1;
        int n = 6;
        while(i<=n){
            int j = 1;
            while(j<=(n-i)){
                System.out.print(" ");
                j++;
            }
            int k = 1;
            while(k<=(2*i-1)){
                System.out.print("*");
                k++;

            }
            System.out.println();
            i++;
        }
    }
    
}
