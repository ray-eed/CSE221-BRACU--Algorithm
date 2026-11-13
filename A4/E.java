import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class E{
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int node = Integer.parseInt(st.nextToken());
        int len = Integer.parseInt(st.nextToken());
        int diff[] = new int[node + 1];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < len; i++) {
            int x = Integer.parseInt(st.nextToken());
            diff[x-1]--;
        }
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < len; i++) {
            int y = Integer.parseInt(st.nextToken());
            diff[y-1]++;
        }
        for (int i = 0; i < node; i++) {
            pw.print(diff[i] + " ");
        }
        pw.flush();
    }
}