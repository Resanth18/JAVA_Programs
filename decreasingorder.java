import java.util.Scanner;

public class decreasingorder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int i = n;

        while (i >= 0) {
            System.out.print(i + " ");
            i--;
        }

        sc.close();
    }
}

