
import java.io.*;
import java.util.*;

public class E {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static PrintWriter pw = new PrintWriter(System.out);

    public static int nextInt() throws IOException {
        while (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return Integer.parseInt(st.nextToken());
    }

    public static void main(String[] args) throws Exception {
        int n = nextInt();
        int m = nextInt();
        int[] from = new int[m];
        int[] to = new int[m];
        int[] weight = new int[m];
        for (int i = 0; i < m; i++) {
            from[i] = nextInt();
        }
        for (int i = 0; i < m; i++) {
            to[i] = nextInt();
        }
        for (int i = 0; i < m; i++) {
            weight[i] = nextInt();
        }
        ArrayList<Integer>[] adj = new ArrayList[n + 1];
        ArrayList<Integer>[] adjWeight = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
            adjWeight[i] = new ArrayList<>();
        }
        for (int i = 0; i < m; i++) {
            adj[from[i]].add(to[i]);
            adjWeight[from[i]].add(weight[i]);
        }
        long[][] dist = new long[n + 1][3];
        for (int i = 1; i <= n; i++) {
            Arrays.fill(dist[i], Long.MAX_VALUE);
        }
        PriorityQueue<long[]> pq = new PriorityQueue<>((x, y) -> Long.compare(x[0], y[0]));
        dist[1][2] = 0;
        pq.add(new long[]{0, 1, 2});
        while (!pq.isEmpty()) {
            long[] top = pq.poll();

            long d = top[0];
            int node = (int) top[1];
            int lastParity = (int) top[2];

            if (d != dist[node][lastParity]) continue;

            for (int i = 0; i < adj[node].size(); i++) {
                int next = adj[node].get(i);
                int w = adjWeight[node].get(i);

                int parity = w % 2;

                if (lastParity != 2 && lastParity == parity) {
                    continue;
                }

                long candidate = d + w;

                if (candidate < dist[next][parity]) {
                    dist[next][parity] = candidate;
                    pq.add(new long[]{candidate, next, parity});
                }
            }
        }

        long ans = Math.min(dist[n][0], dist[n][1]);

        if (ans == Long.MAX_VALUE) {
            pw.println(-1);
        } else {
            pw.println(ans);
        }

        pw.flush();
    }
}
