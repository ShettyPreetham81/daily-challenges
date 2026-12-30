import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        FastScanner fs = new FastScanner(System.in);
        int n = fs.nextInt();
        long[] a = new long[n];

        long sum = 0;
        long currVal = 0;

        for (int i = 0; i < n; i++) {
            a[i] = fs.nextLong();
            sum += a[i];
            currVal += (long) i * a[i];
        }

        long maxVal = currVal;

        // Left-rotate by 1 in each step:
        // R_k = R_(k-1) - sum + n * a[k - 1]
        for (int i = 0; i < n; i++) {
            currVal = currVal - sum + (long) n * a[i];
            if (currVal > maxVal) {
                maxVal = currVal;
            }
        }

        System.out.println(maxVal);
    }

    static class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;

        FastScanner(InputStream is) {
            in = is;
        }

        private int readByte() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }

        int nextInt() throws IOException {
            return (int) nextLong();
        }

        long nextLong() throws IOException {
            int c = readByte();
            while (c <= ' ' && c != -1) c = readByte();
            if (c == -1) return Long.MIN_VALUE;

            long sign = 1;
            if (c == '-') {
                sign = -1;
                c = readByte();
            }

            long val = 0;
            while (c > ' ') {
                val = val * 10 + (c - '0');
                c = readByte();
            }
            return val * sign;
        }
    }
}