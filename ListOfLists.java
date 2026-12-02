import java.io.*;

class ListOfLists {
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
            int c, sign = 1, res = 0;
            do {
                c = readByte();
                if (c == -1) return Integer.MIN_VALUE;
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
        int T = fs.nextInt();
        if (T == Integer.MIN_VALUE) return;

        StringBuilder out = new StringBuilder();
        while (T-- > 0) {
            int N = fs.nextInt();
            int[] freq = new int[N + 1];
            int maxFreq = 0;

            for (int i = 0; i < N; i++) {
                int val = fs.nextInt();
                if (val >= 1 && val <= N) {
                    freq[val]++;
                    if (freq[val] > maxFreq) {
                        maxFreq = freq[val];
                    }
                }
            }

            if (maxFreq == N) {
                out.append(0).append('\n');
            } else if (maxFreq <= 1) {
                out.append(-1).append('\n');
            } else {
                out.append((N - maxFreq) + 1).append('\n');
            }
        }
        System.out.print(out.toString());
    }
}