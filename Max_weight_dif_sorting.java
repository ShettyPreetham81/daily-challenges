import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) {
            return;
        }

        StringTokenizer st = new StringTokenizer(line);
        while (!st.hasMoreTokens()) {
            line = br.readLine();
            if (line == null) {
                return;
            }
            st = new StringTokenizer(line);
        }

        int t = Integer.parseInt(st.nextToken());
        StringBuilder out = new StringBuilder();

        for (int tc = 0; tc < t; tc++) {
            int n = Integer.parseInt(nextToken(br));
            int k = Integer.parseInt(nextToken(br));

            long[] weights = new long[n];
            long totalSum = 0;

            for (int i = 0; i < n; i++) {
                weights[i] = Long.parseLong(nextToken(br));
                totalSum += weights[i];
            }

            Arrays.sort(weights);

            long sumSmall = 0;
            for (int i = 0; i < k; i++) {
                sumSmall += weights[i];
            }

            long sumLarge = 0;
            for (int i = n - k; i < n; i++) {
                sumLarge += weights[i];
            }

            long diffWithSmallestK = Math.abs((totalSum - sumSmall) - sumSmall);
            long diffWithLargestK = Math.abs((totalSum - sumLarge) - sumLarge);
            long maxDiff = Math.max(diffWithSmallestK, diffWithLargestK);

            out.append(maxDiff).append('\n');
        }

        System.out.print(out.toString());
    }

    private static StringTokenizer currentTokenizer = new StringTokenizer("");

    private static String nextToken(BufferedReader br) throws Exception {
        while (!currentTokenizer.hasMoreTokens()) {
            String nextLine = br.readLine();
            if (nextLine == null) {
                throw new IllegalStateException("Unexpected end of input");
            }
            currentTokenizer = new StringTokenizer(nextLine);
        }
        return currentTokenizer.nextToken();
    }
}