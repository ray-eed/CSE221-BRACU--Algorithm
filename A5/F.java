
import java.io.*;
import java.util.*;

public class F {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static PrintWriter pw = new PrintWriter(System.out);
    static StringTokenizer st;
    static int nextInt() throws IOException {while (st == null || !st.hasMoreTokens()) {st = new StringTokenizer(br.readLine());} return Integer.parseInt(st.nextToken());}
    static ArrayList<Integer>[] adj;

    public static void main(String[] args) throws IOException {
        st = new StringTokenizer(br.readLine());
        int n = nextInt();
        int m = nextInt();
        int q = nextInt();
        adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
        }
        for (int i = 0; i < m; i++) {
            int u = nextInt();
            int v = nextInt();
            adj[u].add(v);
            adj[v].add(u);
        }
        int[] component = new int[n + 1];
        int[] stack = new int[n];
        int id = 0;
        for (int i = 1; i <= n; i++) {
            if (component[i] == 0) {
                id++;
                int top = 0;
                stack[top++] = i;
                component[i] = id;
                while (top > 0) {
                    int current = stack[--top];
                    for (int next : adj[current]) {
                        if (component[next] == 0) {
                            component[next] = id;
                            stack[top++] = next;
                        }
                    }
                }
            }
        }
        for (int i = 0; i < q; i++) {
            int x = nextInt();
            int y = nextInt();
            if (component[x] == component[y]) {
                pw.println("YES");
            } else {
                pw.println("NO");
            }
        }
        pw.flush();
    }
}
