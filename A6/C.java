import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.StringTokenizer;

public class C {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static PrintWriter pw = new PrintWriter(System.out);
    public static int nextInt() throws IOException{
        while(st==null || !st.hasMoreTokens()){st = new StringTokenizer(br.readLine());}
        return Integer.parseInt(st.nextToken());}
     public static int bfs(int n, int x1, int y1, int x2, int y2) {
        int[] dx = {-2, -2, -1, -1, 1, 1, 2, 2};
        int[] dy = {-1, 1, -2, 2, -2, 2, -1, 1};
        int total = n * n;
        int[] dist = new int[total];
        Arrays.fill(dist, -1);
        int[] queue = new int[total];
        x1--;
        y1--;
        x2--;
        y2--;
        int start = x1 * n + y1;
        int target = x2 * n + y2;
        int front = 0;
        int rear = 0;
        queue[rear++] = start;
        dist[start] = 0;
        while(front < rear) {
            int current = queue[front++];
            if(current == target) {
                return dist[current];
            }
            int x = current / n;
            int y = current % n;
            for(int i = 0; i < 8; i++) {
                int nx = x + dx[i];
                int ny = y + dy[i];
                if(nx >= 0 && nx < n && ny >= 0 && ny < n) {
                    int next = nx * n + ny;
                    if(dist[next] == -1) {
                        dist[next] = dist[current] + 1;
                        queue[rear++] = next;
                    }
                }
            }
        }
        return -1;
    }
    public static void main(String[] args) throws Exception{
        int size = nextInt();
        int x1 = nextInt();
        int y1 = nextInt();
        int x2 = nextInt();
        int y2 = nextInt();
        int ans = bfs(size, x1, y1, x2, y2);
        pw.println(ans);
        pw.flush();
    }  
}
