import java.io.*;
import java.util.*;

public class C {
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
            adj[v].add(u);
            adjWeight[v].add(w);
        }
        int[] danger = new int[n+1];
        Arrays.fill(danger, Integer.MAX_VALUE);
        boolean[] visited = new boolean[n+1];
        PriorityQueue<int[]> pq = new PriorityQueue<>((x, y) -> Integer.compare(x[0], y[0]));
        danger[1] = 0;
        pq.add(new int[]{0, 1});
        while(!pq.isEmpty()){
            int[] top = pq.poll();
            int node = top[1];
            if(visited[node]) continue;
            visited[node] = true;
            for(int i = 0; i < adj[node].size(); i++){
                int to = adj[node].get(i);
                int weight = adjWeight[node].get(i);
                int candidate = Math.max(danger[node], weight); 
                if(!visited[to] && candidate < danger[to]){
                    danger[to] = candidate;
                    pq.add(new int[]{danger[to], to});
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for(int i = 1; i <= n; i++){
            int val = (danger[i] == Integer.MAX_VALUE) ? -1 : danger[i];
            sb.append(val);
            if(i != n) sb.append(" ");
        }
        pw.println(sb);
        pw.flush();
    }
}