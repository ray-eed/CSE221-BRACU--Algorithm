
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.*;

public class E {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static PrintWriter pw = new PrintWriter(System.out);
    public static int nextInt() throws IOException {
        while(st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return Integer.parseInt(st.nextToken());
    }
    public static void main(String[] args) throws Exception {
        int n = nextInt();
        int m = nextInt();
        int s = nextInt();
        int q = nextInt();
        ArrayList<Integer>[] adj = new ArrayList[n+1];
        for(int i = 0; i <= n; i++) {
            adj[i]= new ArrayList<>();
        }
        for(int i = 0; i < m; i++) {
            int u = nextInt();
            int v = nextInt();
            adj[u].add(v);
            adj[v].add(u);
        }
        int[] dist = new int[n + 1];
        Arrays.fill(dist, -1);
        int[] queue = new int[n + 1];
        int front = 0, rear = 0;
        for(int i = 0; i < s; i++) {
            int source = nextInt();
            if(dist[source] == -1) {
                dist[source] = 0;
                queue[rear++] = source;
            }
        }
        int[] destinations = new int[q];
        for(int i = 0; i < q; i++) {
            destinations[i] = nextInt();
        }
        while(front<rear) {
            int u = queue[front++];
            for(int v : adj[u]) {
                if(dist[v] == -1) {
                    dist[v] = dist[u] + 1;
                    queue[rear++] = v;
                }
            }
        }
        for(int i = 0; i < q; i++) {
            if(i > 0) {
                pw.print(" ");
            }
            pw.print(dist[destinations[i]]);
        }
        pw.println();
        pw.flush();
    }
}
