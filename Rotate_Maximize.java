import java.io.*;
import java.util.*;

class Codechef {
    static class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;

        FastScanner(InputStream in) {
            this.in = in;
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
            int c, sign = 1, res = 0;
            do {
                c = readByte();
                if (c == -1) return 0;
            } while (c <= ' ');
            if (c == '-') {
                sign = -1;
                c = readByte();
            }
            while (c > ' ') {
                res = res * 10 + (c - '0');
                c = readByte();
            }
            return res * sign;
        }

        long nextLong() throws IOException {
            int c, sign = 1;
            long res = 0;
            do {
                c = readByte();
                if (c == -1) return 0;
            } while (c <= ' ');
            if (c == '-') {
                sign = -1;
                c = readByte();
            }
            while (c > ' ') {
                res = res * 10 + (c - '0');
                c = readByte();
            }
            return res * sign;
        }
    }

    public static void main(String[] args) throws Exception {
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
}