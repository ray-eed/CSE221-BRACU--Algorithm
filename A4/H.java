import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class H{
    public static int gcd (int a, int b) {
        while (b != 0) {
            int g = a % b;
            a = b;
            b = g;
        }
        return a;
    }
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int ver = Integer.parseInt(st.nextToken());
        int que = Integer.parseInt(st.nextToken());
        ArrayList<Integer> list[]= new ArrayList[ver+1];
        for (int i = 1; i <= ver; i++) {
            list[i] = new ArrayList<>();
        }
        for (int i = 1; i <= ver; i++) {
            for (int j = 1; j <= ver; j++) {
                if (i != j && (gcd(i, j) == 1)) {
                    list[i].add(j);
                }
            }
        }
        while (que-- > 0) {
            st = new StringTokenizer(br.readLine());
            int X = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            if (K > list[X].size()) {
                pw.println(-1);
            }
            else {
                pw.println(list[X].get(K - 1));
            }
        }
        pw.flush();
    }
}