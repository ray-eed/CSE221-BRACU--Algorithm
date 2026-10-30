import java.io.*;
import java.util.*;

public class E {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        String line = br.readLine();
        if (line == null) return;
        int n = Integer.parseInt(line.trim());
        int[] a = new int[n];

        if (n > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                while (!st.hasMoreTokens()) {
                    st = new StringTokenizer(br.readLine());
                }
                a[i] = Integer.parseInt(st.nextToken());
            }
        }

        StringBuilder sb = new StringBuilder();
        int count = 0;

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < n; j++) {
                boolean swapped = false;
                for (int k = i; k + 2 < n; k += 2) {
                    if (a[k] > a[k + 2]) {
                        int tmp = a[k];
                        a[k] = a[k + 2];
                        a[k + 2] = tmp;

                        sb.append(k + 1).append(' ').append(k + 3).append('\n');
                        count++;
                        swapped = true;
                    }
                }
                if (!swapped) break;
            }
        }

        boolean flag = true;
        for (int i = 0; i + 1 < n; i++) {
            if (a[i] > a[i + 1]) {
                flag = false;
                break;
            }
        }

        if (flag) {
            pw.println("YES");
            pw.println(count);
            pw.print(sb);
        } else {
            pw.println("NO");
        }

        pw.flush();
    }
}