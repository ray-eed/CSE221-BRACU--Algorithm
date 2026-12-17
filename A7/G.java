
import java.io.*;
import java.util.*;

public class G {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static PrintWriter pw = new PrintWriter(System.out);

    public static int nextInt() throws IOException {
        while (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return Integer.parseInt(st.nextToken());
    }

    public static long nextLong() throws IOException {
        while (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return Long.parseLong(st.nextToken());
    }

    public static void main(String[] args) throws Exception {
        int t = nextInt();

        while (t-- > 0) {
            int n = nextInt();
            int m = nextInt();

            int[] u = new int[m];
            int[] v = new int[m];
            long[] w = new long[m];

            for (int i = 0; i < m; i++) {
                u[i] = nextInt();
                v[i] = nextInt();
                w[i] = nextLong();
            }

            long[] dist = new long[n + 1];
            Arrays.fill(dist, Long.MAX_VALUE);

            dist[1] = 0;

            for (int i = 1; i < n; i++) {
                boolean updated = false;

                for (int j = 0; j < m; j++) {
                    if (dist[u[j]] != Long.MAX_VALUE) {
                        long candidate = dist[u[j]] + w[j];

                        if (candidate < dist[v[j]]) {
                            dist[v[j]] = candidate;
                            updated = true;
                        }
                    }
                }

                if (!updated) {
                    break;
                }
            }

            pw.println(dist[n]);
        }

        pw.flush();
    }
}
