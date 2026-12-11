import java.io.*;
import java.util.*;

public class D {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static PrintWriter pw = new PrintWriter(System.out);
    public static int nextInt() throws IOException{
        while(st==null || !st.hasMoreTokens()){st = new StringTokenizer(br.readLine());}
        return Integer.parseInt(st.nextToken());}
    public static int[] bfs(int start, int n, ArrayList<Integer>[] adj) {
        int[] dist = new int[n+1];
        Queue<Integer> queue = new LinkedList<>();
        Arrays.fill(dist, -1);
        dist[start] = 0;
        queue.add(start);
        while(!queue.isEmpty()) {
            int u = queue.poll();
            for(int x : adj[u]) {
                if(dist[x] == -1) {
                    dist[x] = dist[u] + 1;
                    queue.add(x);
                }
            }
        }
        int farthest = start;
        for(int i = 1; i <= n; i++) {
            if(dist[i] > dist[farthest]) {
                farthest = i;
            }
        }
        return new int[]{farthest, dist[farthest]};
    }
    public static void main(String[] args) throws Exception{
        int n = nextInt();
        ArrayList<Integer>[] adj = new ArrayList[n+1];
        for(int i = 1;i<=n;i++){
            adj[i] = new ArrayList<>();
        }
        for(int i = 0;i<(n-1);i++){
            int a = nextInt();
            int b = nextInt();
            adj[a].add(b);
            adj[b].add(a);
        }
        int[] first = bfs(1, n, adj);
        int A = first[0];
        int[] second = bfs(A, n, adj);
        int B = second[0];
        int diameter = second[1];
        pw.println(diameter);
        pw.println(A + " " + B);
        pw.flush();
    }
}