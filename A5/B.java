import java.io.*;
import java.util.*;

public class B {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static PrintWriter pw = new PrintWriter(System.out);
    static StringTokenizer st;
    static int nextInt() throws IOException {while (st == null || !st.hasMoreTokens()) {st = new StringTokenizer(br.readLine());} return Integer.parseInt(st.nextToken());}
    static ArrayList<Integer>[] adj;
    static boolean[] visited;
    static StringBuilder result = new StringBuilder();
    static void dfs(int u) {
        visited[u] = true;
        result.append(u).append(" ");
        for (int v : adj[u]) {
            if (!visited[v]) {
                dfs(v);
            }
        }
    }
    public static void main(String[] args) throws IOException {
        st = new StringTokenizer(br.readLine());
        int n = nextInt();
        int m = nextInt();
        adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
        }
        int[] u = new int[m];
        int[] v = new int[m];
        for (int i = 0; i < m; i++) {
            u[i] = nextInt();
        }
        for (int i = 0; i < m; i++) {
            v[i] = nextInt();
        }
        for (int i = 0; i < m; i++) {
            adj[u[i]].add(v[i]);
            adj[v[i]].add(u[i]);
        }
        visited = new boolean[n + 1];
        dfs(1);
        pw.println(result);
        pw.flush();
    }
}