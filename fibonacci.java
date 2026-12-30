import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Codechef {
    private static final long MOD = 1_000_000_007L;
    private static final int MAX_F = 100_000;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = nextTokens(br);
        if (st == null) return;

        int N = Integer.parseInt(st.nextToken());
        int Q = Integer.parseInt(st.nextToken());

        int[] I = new int[N + 1];
        int maxVal = 1;
        int read = 0;
        while (read < N) {
            st = nextTokens(br);
            if (st == null) return;
            while (st.hasMoreTokens() && read < N) {
                read++;
                I[read] = Integer.parseInt(st.nextToken());
                if (I[read] > maxVal) {
                    maxVal = I[read];
                }
            }
        }
        maxVal = Math.min(maxVal, MAX_F);

        long[] fib = new long[maxVal + 1];
        fib[1] = 1L;
        if (maxVal >= 2) {
            fib[2] = 1L;
        }
        for (int k = 3; k <= maxVal; k++) {
            fib[k] = (fib[k - 1] + fib[k - 2]) % MOD;
        }

        long[] pref = new long[N + 1];
        for (int i = 1; i <= N; i++) {
            pref[i] = (pref[i - 1] + fib[I[i]]) % MOD;
        }

        StringBuilder out = new StringBuilder();
        for (int q = 0; q < Q; q++) {
            st = nextTokens(br);
            if (st == null) return;
            int L = Integer.parseInt(st.nextToken());
            int R = Integer.parseInt(st.nextToken());

            long ans = (pref[R] - pref[L - 1]) % MOD;
            if (ans < 0) {
                ans += MOD;
            }
            out.append(ans).append('\n');
        }

        System.out.print(out.toString());
    }

    private static StringTokenizer nextTokens(BufferedReader br) throws IOException {
        String line;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (!line.isEmpty()) {
                return new StringTokenizer(line);
            }
        }
        return null;
    }
}