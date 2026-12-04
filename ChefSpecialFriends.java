// submission Id:1405332751

import java.util.*;
import java.lang.*;
import java.io.*;

class Post {
    boolean isSpecial;
    int popularity;
    String content;

    Post(boolean isSpecial, int popularity, String content) {
        this.isSpecial = isSpecial;
        this.popularity = popularity;
        this.content = content;
    }
}

class ChefSpecialFriends {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }

        int n = sc.nextInt();
        int m = sc.nextInt();

        Set<Integer> specialFriends = new HashSet<>();
        for (int i = 0; i < n; i++) {
            specialFriends.add(sc.nextInt());
        }

        List<Post> posts = new ArrayList<>(m);
        for (int i = 0; i < m; i++) {
            int f = sc.nextInt();
            int p = sc.nextInt();
            String s = sc.next();
            posts.add(new Post(specialFriends.contains(f), p, s));
        }

        posts.sort((a, b) -> {
            if (a.isSpecial != b.isSpecial) {
                return a.isSpecial ? -1 : 1;
            }
            return Integer.compare(b.popularity, a.popularity);
        });

        StringBuilder out = new StringBuilder();
        for (Post post : posts) {
            out.append(post.content).append('\n');
        }
        System.out.print(out.toString());
       
    }
    
}