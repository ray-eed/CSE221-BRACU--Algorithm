import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class D{
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int node = Integer.parseInt(st.nextToken());
        int len = Integer.parseInt(st.nextToken());
        int degree[] = new int[node + 1];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < len; i++) {
            degree[Integer.parseInt(st.nextToken())]++;
        }
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < len; i++) {
            degree[Integer.parseInt(st.nextToken())]++;
        }
        int oddDeg = 0;
        for (int i = 1; i <= node; i++) {
            if ((degree[i] & 1) == 1) oddDeg++;
        }
        if (oddDeg == 0 || oddDeg == 2) {
            pw.print("YES");
        }
        else {
            pw.print("NO");
        }
        pw.flush();
    }
}