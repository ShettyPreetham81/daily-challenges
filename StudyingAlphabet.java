//submission Id: 1407447124

import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNext()) {
            return;
        }
        String s = sc.next();

        boolean[] known = new boolean[26];
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                known[ch - 'a'] = true;
            }
        }

        if (!sc.hasNextInt()) {
            return;
        }
        int n = sc.nextInt();

        StringBuilder out = new StringBuilder();
        for (int i = 0; i < n; i++) {
            String word = sc.next();
            boolean canRead = true;

            for (int j = 0; j < word.length(); j++) {
                char ch = word.charAt(j);
                if (ch < 'a' || ch > 'z' || !known[ch - 'a']) {
                    canRead = false;
                    break;
                }
            }

            out.append(canRead ? "Yes" : "No").append('\n');
        }

        System.out.print(out.toString());
    }
}
