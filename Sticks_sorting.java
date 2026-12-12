import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] sticks = new int[n];
            for (int i = 0; i < n; i++) {
                sticks[i] = sc.nextInt();
            }

            Arrays.sort(sticks);

            int largestPair = -1;
            int secondLargestPair = -1;

            // Scan from largest to smallest to form pairs
            for (int i = n - 1; i > 0; i--) {
                if (sticks[i] == sticks[i - 1]) {
                    if (largestPair == -1) {
                        largestPair = sticks[i];
                    } else {
                        secondLargestPair = sticks[i];
                        break;
                    }
                    // Skip the paired stick so it isn't reused
                    i--;
                }
            }

            if (largestPair != -1 && secondLargestPair != -1) {
                System.out.println((long) largestPair * secondLargestPair);
            } else {
                System.out.println(-1);
            }
        }
    }
}