import java.util.Scanner;

public class intintosumtwointleetcode {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // Fill array from 1..n
        int nums[] = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = i + 1;
        }

        // Find pair
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                if (nums[i] + nums[j] == n && !countZero(nums[i]) && !countZero(nums[j])) {
                    System.out.println("[" + nums[i] + "," + nums[j] + "]");
                    return; // stop after first valid pair
                }
            }
        }
    }

    // helper method
    private static boolean countZero(int x) {
        while (x > 0) {
            if (x % 10 == 0) return true;
            x /= 10;
        }
        return false;
    }
}