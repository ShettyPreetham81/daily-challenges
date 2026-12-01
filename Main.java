import java.util.*;

public class Main {
    static String sortByFrequency(String s) {
        int[] cnt = new int[128];
        for (char c : s.toCharArray()) cnt[c]++;

        List<Integer> chars = new ArrayList<>();
        for (int i = 0; i < 128; i++) if (cnt[i] > 0) chars.add(i);

        chars.sort((a, b) -> cnt[a] != cnt[b] ? cnt[b] - cnt[a] : a - b);

        StringBuilder sb = new StringBuilder();
        for (int c : chars)
            for (int i = 0; i < cnt[c]; i++) sb.append((char) c);
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.println(sortByFrequency(s));
        sc.close();
    }
}