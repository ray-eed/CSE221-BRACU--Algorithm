
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.*;

public class H {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static PrintWriter pw = new PrintWriter(System.out);
    public static String nextToken() throws IOException {
        while(st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return st.nextToken();
    }
    public static int bfs(String start, String target, HashSet<String> forbidden) {
        Queue<String> q = new LinkedList<>();
        HashMap<String, Integer> distance = new HashMap<>();
        q.add(start);
        distance.put(start, 0);
        while(!q.isEmpty()) {
            String current = q.poll();
            int steps = distance.get(current);
            if(current.equals(target)) {
                return steps;
            }
            for(int i = 0; i < 4; i++) {
                char[] arr = current.toCharArray();
                int digit = arr[i] - '0';
                int next = (digit + 1) % 10;
                arr[i] = (char)('0' + next);
                String neighbor = new String(arr);
                if(!forbidden.contains(neighbor) &&
                   !distance.containsKey(neighbor)) {
                    distance.put(neighbor, steps + 1);
                    q.add(neighbor);
                }
                int prev = (digit + 9) % 10;
                arr[i] = (char)('0' + prev);
                neighbor = new String(arr);
                if(!forbidden.contains(neighbor) &&
                   !distance.containsKey(neighbor)) {
                    distance.put(neighbor, steps + 1);
                    q.add(neighbor);
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) throws Exception {
        String s = nextToken();
        String c = nextToken();
        int n = Integer.parseInt(nextToken());
        HashSet<String> forbidden = new HashSet<>();
        for(int i = 0; i < n; i++) {forbidden.add(nextToken());}
        int ans = bfs(s, c, forbidden);
        pw.println(ans);
        pw.flush();
    }
}
