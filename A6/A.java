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
        int t = nextInt();
        while(t-->0){
            int n = nextInt();
            int m = nextInt();
            Queue<Integer> queue = new LinkedList<>();
            int[] inDegree = new int[n+1];
            ArrayList<Integer>[] adj = new ArrayList[n+1];
            for(int i = 1;i<=n;i++){
                adj[i] = new ArrayList<>();
            }
            for(int i = 0;i<m;i++){
                int a = nextInt();
                int b = nextInt();
                adj[a].add(b);
                inDegree[b]++;
            }
            for(int i = 1; i <= n; i++) {
                if(inDegree[i] == 0) {
                    queue.add(i);
                }
            }
            int count = 0;
            StringBuilder sb = new StringBuilder();
            while(!queue.isEmpty()){
                int u = queue.poll();
                count++;
                sb.append(u).append(" ");
                for(int x:adj[u]){
                    inDegree[x]--;
                    if(inDegree[x] == 0){
                    queue.offer(x);
                    }
                }
            }
            if(count == n){
                pw.println(sb);
            } else {
                pw.println(-1);
            }
        }
        pw.flush();
    }
}
