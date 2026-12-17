import java.io.*;
import java.util.*;

public class D {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static PrintWriter pw = new PrintWriter(System.out);
    public static int nextInt() throws IOException{
        while(st==null || !st.hasMoreTokens()){st = new StringTokenizer(br.readLine());}
        return Integer.parseInt(st.nextToken());
    }
    public static void main(String[] args) throws Exception{
        int n = nextInt();
        int m = nextInt();
        int s = nextInt();
        int d = nextInt();

        int[] weight = new int[n+1];
        for(int i = 1; i <= n; i++) weight[i] = nextInt();

        ArrayList<Integer>[] adj = new ArrayList[n+1];
        for(int i = 1;i<=n;i++){
            adj[i] = new ArrayList<>();
        }
        for(int i = 0;i<m;i++){
            int u = nextInt();
            int v = nextInt();
            adj[u].add(v); 
        }

        long[] dist = new long[n+1]; 
        Arrays.fill(dist, Long.MAX_VALUE);
        boolean[] visited = new boolean[n+1];
        PriorityQueue<long[]> pq = new PriorityQueue<>((x, y) -> Long.compare(x[0], y[0]));
        dist[s] = weight[s]; 
        pq.add(new long[]{dist[s], s});

        while(!pq.isEmpty()){
            long[] top = pq.poll();
            int node = (int) top[1];
            if(visited[node]) continue;
            visited[node] = true;
            if(node == d) break;

            for(int i = 0; i < adj[node].size(); i++){
                int to = adj[node].get(i);
                long candidate = dist[node] + weight[to]; 
                if(!visited[to] && candidate < dist[to]){
                    dist[to] = candidate;
                    pq.add(new long[]{dist[to], to});
                }
            }
        }

        if(dist[d] == Long.MAX_VALUE){
            pw.println(-1);
        } else {
            pw.println(dist[d]);
        }
        pw.flush();
    }
}
