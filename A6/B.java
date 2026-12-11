import java.io.*;
import java.util.*;
public class B {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static PrintWriter pw = new PrintWriter(System.out);
    public static int nextInt() throws IOException{
        while(st==null || !st.hasMoreTokens()){st = new StringTokenizer(br.readLine());}
        return Integer.parseInt(st.nextToken());}
    public static void main(String[] args) throws Exception{
        int n = nextInt();
        int m = nextInt();
        ArrayList<Integer>[] adj = new ArrayList[n+1];
        for(int i = 1;i<=n;i++){
            adj[i] = new ArrayList<>();
        }
        for(int i = 0;i<m;i++){
            int a = nextInt();
            int b = nextInt();
            adj[a].add(b);
            adj[b].add(a);
        }
        int[] who = new int[n+1];
        Queue<Integer> queue = new LinkedList<>();
        int ans = 0;
         for(int i = 1; i <= n; i++) {
            if(who[i] == 0) {
                int robots = 0;
                int humans = 0;
                queue.add(i);
                who[i] = 1;
                while(!queue.isEmpty()) {
                    int u = queue.poll();
                    if(who[u] == 1) {
                        robots++;
                    } else {
                        humans++;
                    }
                    for(int x : adj[u]) {
                        if(who[x] == 0) {
                            who[x] = 3 - who[u];
                            queue.add(x);
                        }
                    }
                }
                ans += Math.max(robots, humans);
            }
        }
        pw.println(ans);
        pw.flush();
    }
}
