import java.io.*;
import java.util.Scanner;

class suma {
    public static void main(String[] args) 
        throws IOException {

        // Taking input as a string
        InputStreamReader kk = new InputStreamReader(System.in);
        BufferedReader bk = new BufferedReader(kk);
        System.out.println("Enter a value");
        int ko = Integer.parseInt(bk.readLine());
        System.out.print(ko+2); 
    }
}