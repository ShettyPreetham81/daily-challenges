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
        long[] a = new long[n];
        HashSet<Long> set = new HashSet<>(n * 2);

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextLong();
            set.add(a[i]);
        }

        StringBuilder sb = new StringBuilder();
        int count = 0;

        // Because the array is strictly increasing, iterating (i, j) in order
        // naturally produces triplets in lexicographically increasing order.
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                long ai = a[i];
                long aj = a[j];

                if (aj % ai == 0) {
                    long r = aj / ai;
                    long ak = aj * r;

                    if (ak <= 1_000_000_000L && set.contains(ak)) {
                        sb.append(ai).append(' ').append(aj).append(' ').append(ak).append('\n');
                        count++;
                    }
                }
            }
        }

        if (count == 0) {
            System.out.println(-1);
        } else {
            System.out.print(sb.toString());
        }

        sc.close();
    }
}