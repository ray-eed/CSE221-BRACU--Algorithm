
import java.io.*;
import java.util.*;

public class F {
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
        int s = nextInt();
        int dest = nextInt();

        ArrayList<Integer>[] adj = new ArrayList[n + 1];
        ArrayList<Integer>[] adjWeight = new ArrayList[n + 1];

        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
            adjWeight[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            int u = nextInt();
            int v = nextInt();
            int w = nextInt();

            adj[u].add(v);
            adjWeight[u].add(w);

            adj[v].add(u);
            adjWeight[v].add(w);
        }

        long[] dist1 = new long[n + 1];
        long[] dist2 = new long[n + 1];

        Arrays.fill(dist1, Long.MAX_VALUE);
        Arrays.fill(dist2, Long.MAX_VALUE);

        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (x, y) -> Long.compare(x[0], y[0])
        );

        dist1[s] = 0;
        pq.add(new long[]{0, s});

        while (!pq.isEmpty()) {
            long[] top = pq.poll();

            long d = top[0];
            int node = (int) top[1];

            if (d != dist1[node] && d != dist2[node]) {
                continue;
            }

            for (int i = 0; i < adj[node].size(); i++) {
                int to = adj[node].get(i);
                int weight = adjWeight[node].get(i);

                long candidate = d + weight;

                if (candidate < dist1[to]) {
                    dist2[to] = dist1[to];
                    dist1[to] = candidate;

                    pq.add(new long[]{dist1[to], to});

                    if (dist2[to] != Long.MAX_VALUE) {
                        pq.add(new long[]{dist2[to], to});
                    }
                }
                else if (candidate > dist1[to] && candidate < dist2[to]) {
                    dist2[to] = candidate;
                    pq.add(new long[]{dist2[to], to});
                }
            }
        }
        if (dist2[dest] == Long.MAX_VALUE) {
            pw.println(-1);
        } else {
            pw.println(dist2[dest]);
        }
        pw.flush();
    }
}
