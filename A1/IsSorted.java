import java.io.*;
import java.util.*;

public class IsSorted {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int t = Integer.parseInt(br.readLine().trim());
        for (int i = 0; i < t; i++) {
            int n = Integer.parseInt(br.readLine().trim());
            StringTokenizer st = new StringTokenizer(br.readLine());
            boolean isSorted = true;
            int temp = Integer.parseInt(st.nextToken());
            for (int j = 1; j < n; j++) {
                int a = Integer.parseInt(st.nextToken());
                if (a < temp) {
                    isSorted = false;
                }
                temp = a;
            }
            pw.println(isSorted ? "YES" : "NO");
        }
        pw.flush();
    }
}