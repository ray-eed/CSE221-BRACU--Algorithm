import java.io.*;
import java.util.*;

public class B {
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
        int t = nextInt();
        ArrayList<Integer>[] adj = new ArrayList[n+1];       
        ArrayList<Integer>[] adjWeight = new ArrayList[n+1]; 
        for(int i = 1;i<=n;i++){
            adj[i] = new ArrayList<>();
            adjWeight[i] = new ArrayList<>();
        }
        for(int i = 0;i<m;i++){
            int u = nextInt();
            int v = nextInt();
            int w = nextInt();
            adj[u].add(v);
            adjWeight[u].add(w);
        }
        long[] distS = dijkstra(n, adj, adjWeight, s); 
        long[] distT = dijkstra(n, adj, adjWeight, t); 
        long best = Long.MAX_VALUE;
        int bestNode = -1;
        for(int x = 1; x <= n; x++){
            if(distS[x] == Long.MAX_VALUE || distT[x] == Long.MAX_VALUE) continue; 
            long meetTime = Math.max(distS[x], distT[x]);
            if(meetTime < best){
                best = meetTime;
                bestNode = x;
            }
        }
        if(bestNode == -1){
            pw.println(-1);
        } else {
            pw.println(best + " " + bestNode);
        }
        pw.flush();
    }
    static long[] dijkstra(int n, ArrayList<Integer>[] adj, ArrayList<Integer>[] adjWeight, int src){
        long[] dist = new long[n+1];
        Arrays.fill(dist, Long.MAX_VALUE);
        boolean[] visited = new boolean[n+1];
        PriorityQueue<long[]> pq = new PriorityQueue<>((x, y) -> Long.compare(x[0], y[0]));
        dist[src] = 0;
        pq.add(new long[]{0, src});
        while(!pq.isEmpty()){
            long[] top = pq.poll();
            int node = (int) top[1];
            if(visited[node]) continue;
            visited[node] = true;
            for(int i = 0; i < adj[node].size(); i++){
                int to = adj[node].get(i);
                int weight = adjWeight[node].get(i);
                if(!visited[to] && dist[node] + weight < dist[to]){
                    dist[to] = dist[node] + weight;
                    pq.add(new long[]{dist[to], to});
                }
            }
        }
        return dist;
    }
}