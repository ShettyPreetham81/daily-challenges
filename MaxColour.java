// submission ID:1405335815

import java.util.*;
import java.lang.*;
import java.io.*;

class MaxColour {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int maxBalls = 0;

            for (int i = 0; i < n; i++) {
                int count = sc.nextInt();
                if (count > maxBalls) {
                    maxBalls = count;
                }
            }

            System.out.println(maxBalls);
        }
    }
}