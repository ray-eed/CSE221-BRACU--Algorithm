
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class C {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int vertices = Integer.parseInt(br.readLine().trim());
        int[][] arr = new int[vertices][vertices];
        for (int i = 0; i < vertices; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int count = Integer.parseInt(st.nextToken());
            for (int j = 0; j < count; j++) {
                int x = Integer.parseInt(st.nextToken());
                arr[i][x] = 1;
            }
        }
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                pw.print(arr[i][j] + " ");
            }
            pw.println();
        }
        pw.flush();
    }
}
