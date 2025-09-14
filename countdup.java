import java.util.Scanner;
public class countdup{
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array");
        int n = sc.nextInt();
        int arr[] = new int [n];
        System.out.print("Enter numbers");
        int count = 0;
        for(int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        for(int i = 0; i<n; i++){
            Boolean isdistinct = false;

            for(int j=i-1; j>=0; j--){
                if(arr[i] == arr[j]){
                    isdistinct = true;
                    break;
                }
            }
            if(isdistinct){
                count++;
            }
    }
    System.out.println(count);
}
}