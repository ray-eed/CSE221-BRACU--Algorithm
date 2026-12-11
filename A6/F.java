
import java.io.*;
import java.util.*;

public class F {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int n = Integer.parseInt(br.readLine());
        String[] words = new String[n];
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < 26; i++) {adj.add(new ArrayList<>());}
        int[] indegree = new int[26];
        boolean[] used = new boolean[26];
        for(int i = 0; i < n; i++) {
            words[i] = br.readLine();
            for(char c : words[i].toCharArray()) {
                used[c - 'a'] = true;
            }
        }
        boolean invalid = false;
        for(int i = 0; i < n - 1; i++) {
            String a = words[i];
            String b = words[i + 1];
            int j = 0;
            while(j < a.length() && j < b.length() && a.charAt(j) == b.charAt(j)) {
                j++;
            }
            if(j == Math.min(a.length(), b.length())) {
                if(a.length() > b.length()) {
                    invalid = true;
                    break;
                }
            } else {
                int u = a.charAt(j) - 'a';
                int v = b.charAt(j) - 'a';
                adj.get(u).add(v);
                indegree[v]++;
            }
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int total = 0;
        for(int i = 0; i < 26; i++) {
            if(used[i]) {
                total++;
                if(indegree[i] == 0) {
                    pq.add(i);
                }
            }
        }
        StringBuilder ans = new StringBuilder();
        while(!pq.isEmpty()) {
            int u = pq.poll();
            ans.append((char)(u + 'a'));
            for(int v : adj.get(u)) {
                indegree[v]--;

                if(indegree[v] == 0) {
                    pq.add(v);
                }
            }
        }
        if(invalid || ans.length() != total) {
            pw.println(-1);
        } else {
            pw.println(ans);
        }
        pw.flush();
    }
}
