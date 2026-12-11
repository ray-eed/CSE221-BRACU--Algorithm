
import java.io.*;
import java.util.*;

public class G {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static PrintWriter pw = new PrintWriter(System.out);
    static StringTokenizer st;
    public static void main(String[] args) throws IOException {
        st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        String start = st.nextToken();
        String target = st.nextToken();
        ArrayList<Integer>[] groups = new ArrayList[26];
        for(int i = 0; i < 26; i++) {
            groups[i] = new ArrayList<>();
        }
        char[] last = new char[n];
        int source = -1;
        int destination = -1;
        for(int i = 0; i < n; i++) {
            String word = br.readLine();
            int first = word.charAt(0) - 'A';
            last[i] = word.charAt(word.length() - 1);
            groups[first].add(i);
            if(word.equals(start)) source = i;
            if(word.equals(target)) destination = i;
        }
        boolean[] visited = new boolean[n];
        boolean[] expanded = new boolean[26];
        int[] queue = new int[n];
        int front = 0, rear = 0;
        queue[rear++] = source;
        visited[source] = true;
        while(front < rear) {
            int u = queue[front++];
            if(u == destination) break;
            int c = last[u] - 'A';
            if(!expanded[c]) {
                expanded[c] = true;
                for(int v : groups[c]) {
                    if(!visited[v]) {
                        visited[v] = true;
                        queue[rear++] = v;
                    }
                }
            }
        }
        if(visited[destination]) pw.println("YES");
        else pw.println("NO");
        pw.flush();
    }
}
