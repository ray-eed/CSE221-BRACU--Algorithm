import java.io.*;
import java.util.*;

public class G {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;

        String line = br.readLine();
        if (line == null) return;
        st = new StringTokenizer(line);
        int t = Integer.parseInt(st.nextToken());
        StringBuilder sb = new StringBuilder();

        for (int tc = 0; tc < t; tc++) {
            while (st == null || !st.hasMoreTokens()) {
                line = br.readLine();
                if (line == null) break;
                st = new StringTokenizer(line);
            }
            int n = Integer.parseInt(st.nextToken());

            int[] id = new int[n];
            int[] mark = new int[n];

            for (int i = 0; i < n; i++) {
                while (!st.hasMoreTokens()) {
                    st = new StringTokenizer(br.readLine());
                }
                id[i] = Integer.parseInt(st.nextToken());
            }

            for (int i = 0; i < n; i++) {
                while (!st.hasMoreTokens()) {
                    st = new StringTokenizer(br.readLine());
                }
                mark[i] = Integer.parseInt(st.nextToken());
            }

            int swaps = 0;

            for (int i = 0; i < n - 1; i++) {
                int best = i;
                for (int j = i + 1; j < n; j++) {
                    if (mark[j] > mark[best] || (mark[j] == mark[best] && id[j] < id[best])) {
                        best = j;
                    }
                }

                if (best != i) {
                    int tempMark = mark[i];
                    mark[i] = mark[best];
                    mark[best] = tempMark;

                    int tempId = id[i];
                    id[i] = id[best];
                    id[best] = tempId;

                    swaps++;
                }
            }

            sb.append("Minimum swaps: ").append(swaps).append('\n');
            for (int i = 0; i < n; i++) {
                sb.append("ID: ").append(id[i]).append(" Mark: ").append(mark[i]).append('\n');
            }
        }

        pw.print(sb);
        pw.flush();
    }
}