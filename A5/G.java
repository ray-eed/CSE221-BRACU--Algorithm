
import java.io.*;
import java.util.*;

public class G {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static PrintWriter pw = new PrintWriter(System.out);
    static StringTokenizer st;
    static int nextInt() throws IOException {while (st == null || !st.hasMoreTokens()) {st = new StringTokenizer(br.readLine());} return Integer.parseInt(st.nextToken());}
    static ArrayList<Integer>[] adj;
    public static void main(String[] args) throws IOException {
        st = new StringTokenizer(br.readLine());
        int n = nextInt();
        int m = nextInt();
        adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
        }
        int[] indegree = new int[n + 1];
        for (int i = 0; i < m; i++) {
            int u = nextInt();
            int v = nextInt();
            adj[u].add(v);
            indegree[v]++;
        }
        Queue<Integer> queue = new ArrayDeque<>();

        for (int i = 1; i <= n; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }
        int count = 0;
        while (!queue.isEmpty()) {
            int current = queue.poll();
            count++;
            for (int next : adj[current]) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        if (count == n) {
            pw.println("NO");
        } else {
            pw.println("YES");
        }

        pw.flush();
    }
}
