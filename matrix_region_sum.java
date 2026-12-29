import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }

        int n = sc.nextInt();
        int k = sc.nextInt();
        int[][] a = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        int offset = (n - k) / 2;
        long sum = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                boolean inDiag = Math.abs(i - j) <= 1;
                boolean inBorder = (i == 0 || i == n - 1 || j == 0 || j == n - 1);
                boolean inCenter = (i >= offset && i < offset + k && j >= offset && j < offset + k);

                if (inDiag || inBorder || inCenter) {
                    sum += a[i][j];
                }
            }
        }

        System.out.println(sum);
    }
}