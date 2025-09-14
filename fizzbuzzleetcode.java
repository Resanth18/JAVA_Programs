
import java.util.Arrays;
import java.util.Scanner;

public class fizzbuzzleetcode {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Object [] arr =  new Object[n];
        for(int i =0; i<n; i++){
            arr[i] = i+1;
            if((int) arr[i]%15==0) {
                arr[i] = "FizzBuzz"; }
            else if((int) arr[i]%3==0){
                arr[i] = "Fizz";
            }
            else if((int) arr[i]%5==0){
                arr[i] = "Buzz"; }
            else{
                arr[i] = i+1;
            }
            }
            System.out.println(Arrays.toString(arr));
        }
    }
