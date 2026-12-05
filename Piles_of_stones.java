//Submission ID 1405480866



import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Piles_of_stones {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        String line = br.readLine();
        if (line == null) return;
        st = new StringTokenizer(line);
        int t = Integer.parseInt(st.nextToken());

        StringBuilder out = new StringBuilder();
        while (t-- > 0) {
            while (st == null || !st.hasMoreTokens()) {
                String nextLine = br.readLine();
                if (nextLine == null) return;
                st = new StringTokenizer(nextLine);
            }
            int n = Integer.parseInt(st.nextToken());

            long[] piles = new long[n];
            int count = 0;
            while (count < n) {
                while (st == null || !st.hasMoreTokens()) {
                    String nextLine = br.readLine();
                    if (nextLine == null) break;
                    st = new StringTokenizer(nextLine);
                }
                if (st == null || !st.hasMoreTokens()) break;
                piles[count++] = Long.parseLong(st.nextToken());
            }

            Arrays.sort(piles);

            long chefStones = 0;
            for (int i = n - 1; i >= 0; i -= 2) {
                chefStones += piles[i];
            }

            out.append(chefStones).append('\n');
        }

        System.out.print(out.toString());
    }
}