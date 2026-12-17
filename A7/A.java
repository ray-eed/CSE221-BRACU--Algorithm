import java.io.*;
import java.util.*;

public class A {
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
        ArrayList<Integer>[] adj = new ArrayList[n+1];    
        ArrayList<Integer>[] adjWeight = new ArrayList[n+1]; 
        for(int i = 1;i<=n;i++){
            adj[i] = new ArrayList<>();
            adjWeight[i] = new ArrayList<>();
        }
        int[] u = new int[m];
        int[] v = new int[m];
        int[] w = new int[m];
        for(int i = 0;i<m;i++) u[i] = nextInt();
        for(int i = 0;i<m;i++) v[i] = nextInt();
        for(int i = 0;i<m;i++) w[i] = nextInt();
        for(int i = 0;i<m;i++){
            adj[u[i]].add(v[i]);
            adjWeight[u[i]].add(w[i]);
        }
        long[] dist = new long[n+1];
        Arrays.fill(dist, Long.MAX_VALUE);
        int[] parent = new int[n+1];
        Arrays.fill(parent, -1);
        boolean[] visited = new boolean[n+1];
        PriorityQueue<long[]> pq = new PriorityQueue<>((x, y) -> Long.compare(x[0], y[0]));
        dist[s] = 0;
        pq.add(new long[]{0, s});
        while(!pq.isEmpty()){
            long[] top = pq.poll();
            int node = (int) top[1];
            if(visited[node]) continue;
            visited[node] = true;
            if(node == d) break;

            for(int i = 0; i < adj[node].size(); i++){
                int to = adj[node].get(i);
                int weight = adjWeight[node].get(i);
                if(!visited[to] && dist[node] + weight < dist[to]){
                    dist[to] = dist[node] + weight;
                    parent[to] = node;
                    pq.add(new long[]{dist[to], to});
                }
            }
        }
        if(dist[d] == Long.MAX_VALUE){
            pw.println(-1);
        } else {
            pw.println(dist[d]);
            ArrayList<Integer> path = new ArrayList<>();
            int cur = d;
            while(true){
                path.add(cur);
                if(cur == s) break;
                cur = parent[cur];
            }
            Collections.reverse(path);
            StringBuilder sb = new StringBuilder();
            for(int i = 0;i<path.size();i++){
                sb.append(path.get(i));
                if(i != path.size()-1) sb.append(" ");
            }
            pw.println(sb);
        }
        pw.flush();
    }
}