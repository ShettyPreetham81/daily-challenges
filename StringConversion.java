import java.util.*;

class StringConversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();

        while (t-- > 0) {
            String[] words = sc.nextLine().split(" ");
            for (int i = 0; i < words.length; i++) {
                String w = words[i];
                if (!w.equals(w.toUpperCase())) {
                    w = w.substring(0, 1).toUpperCase() + w.substring(1).toLowerCase();
                }
                System.out.print((i > 0 ? " " : "") + w);
            }
            System.out.println();
        }
        sc.close();
    }
}