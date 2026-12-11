
import java.io.*;
import java.util.*;

public class C {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static PrintWriter pw = new PrintWriter(System.out);
    static StringTokenizer st;
    static int nextInt() throws IOException {while (st == null || !st.hasMoreTokens()) {st = new StringTokenizer(br.readLine());}return Integer.parseInt(st.nextToken());}
    public static void main(String[] args) throws IOException {
        int n = nextInt();
        int m = nextInt();
        int s = nextInt();
        int d = nextInt();
        ArrayList<Integer>[] adj = new ArrayList[n + 1];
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
        for (int i = 1; i <= n; i++) {
            Collections.sort(adj[i]);
        }
        boolean[] visited = new boolean[n + 1];
        int[] parent = new int[n + 1];
        int[] distance = new int[n + 1];
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(s);
        visited[s] = true;
        parent[s] = -1;
        while (!queue.isEmpty()) {
            int current = queue.poll();
            for (int next : adj[current]) {
                if (!visited[next]) {
                    visited[next] = true;
                    parent[next] = current;
                    distance[next] = distance[current] + 1;
                    queue.offer(next);
                }
            }
        }
        if (!visited[d]) {
            System.out.println(-1);
        } else {
            ArrayList<Integer> path = new ArrayList<>();
            int current = d;
            while (current != -1) {
                path.add(current);
                current = parent[current];
            }
            Collections.reverse(path);
            pw.println(distance[d]);
            StringBuilder result = new StringBuilder();
            for (int node : path) {
                result.append(node).append(" ");
            }
            pw.println(result);
            pw.flush();
        }
    }
}
