
import java.io.*;
import java.util.*;

public class E {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static PrintWriter pw = new PrintWriter(System.out);
    static StringTokenizer st;
    static int nextInt() throws IOException {while (st == null || !st.hasMoreTokens()) {st = new StringTokenizer(br.readLine());} return Integer.parseInt(st.nextToken());}
    static ArrayList<Integer>[] adj;

    public static void main(String[] args) throws IOException {
        st = new StringTokenizer(br.readLine());
        int n = nextInt();
        int r = nextInt();
        adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
        }
        for (int i = 0; i < n - 1; i++) {
            int u = nextInt();
            int v = nextInt();
            adj[u].add(v);
            adj[v].add(u);
        }
        int q = nextInt();
        int[] parent = new int[n + 1];
        int[] subtree = new int[n + 1];
        int[] order = new int[n];
        int[] stack = new int[n];
        int top = 0;
        int count = 0;
        stack[top++] = r;
        parent[r] = -1;
        while (top > 0) {
            int current = stack[--top];
            order[count++] = current;
            for (int next : adj[current]) {
                if (next != parent[current]) {
                    parent[next] = current;
                    stack[top++] = next;
                }
            }
        }
        for (int i = 1; i <= n; i++) {
            subtree[i] = 1;
        }
        for (int i = count - 1; i > 0; i--) {
            int node = order[i];
            subtree[parent[node]] += subtree[node];
        }
        for (int i = 0; i < q; i++) {
            int x = nextInt();
            pw.println(subtree[x]);
        }
        pw.flush();
    }
}
