
import java.io.*;
import java.util.*;

public class D {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static PrintWriter pw = new PrintWriter(System.out);
    static StringTokenizer st;
    static int nextInt() throws IOException {while (st == null || !st.hasMoreTokens()) {st = new StringTokenizer(br.readLine());}return Integer.parseInt(st.nextToken());}
    static void bfs(int start, ArrayList<Integer>[] adj,
                    int[] parent, int[] distance) {
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(start);
        distance[start] = 0;
        parent[start] = -1;
        while (!queue.isEmpty()) {
             int current = queue.poll();
            for (int next : adj[current]) {
                if (distance[next] == -1) {
                    distance[next] = distance[current] + 1;
                    parent[next] = current;
                    queue.offer(next);
                }
            }
        }
    }
    static ArrayList<Integer> getPath(int start, int end, int[] parent) {
        ArrayList<Integer> path = new ArrayList<>();
        int current = end;
        while (current != -1) {
            path.add(current);
            current = parent[current];
        }
        Collections.reverse(path);
        return path;
    }

    public static void main(String[] args) throws IOException {
        int n = nextInt();
        int m = nextInt();
        int s = nextInt();
        int d = nextInt();
        int k = nextInt();
        ArrayList<Integer>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
        }
        for (int i = 0; i < m; i++) {
            int u = nextInt();
            int v = nextInt();
            adj[u].add(v);
        }
        int[] parent1 = new int[n + 1];
        int[] distance1 = new int[n + 1];
        int[] parent2 = new int[n + 1];
        int[] distance2 = new int[n + 1];
        Arrays.fill(distance1, -1);
        Arrays.fill(distance2, -1);
        bfs(s, adj, parent1, distance1);
        bfs(k, adj, parent2, distance2);
        if (distance1[k] == -1 || distance2[d] == -1) {
            System.out.println(-1);
        } else {
            ArrayList<Integer> path1 = getPath(s, k, parent1);
            ArrayList<Integer> path2 = getPath(k, d, parent2);
            ArrayList<Integer> result = new ArrayList<>();
            result.addAll(path1);
            for (int i = 1; i < path2.size(); i++) {
                result.add(path2.get(i));
            }
            pw.println(distance1[k] + distance2[d]);
            StringBuilder output = new StringBuilder();
            for (int node : result) {
                output.append(node).append(" ");
            }
            pw.println(output);
            pw.flush();
        }
    }
}
