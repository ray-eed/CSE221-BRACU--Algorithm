import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class F{
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int size = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        int x = Integer.parseInt(st.nextToken());
        int y = Integer.parseInt(st.nextToken());
        int dx[] = {-1, -1, -1, 0, 0, 1, 1, 1};
        int dy[] = {-1, 0, 1, -1, 1, -1,  0, 1};
        ArrayList<int[]> opt = new ArrayList<>();
        int count = 0; 
        for (int i = 0; i < 8; i++) {
            int nx = x + dx[i];
            int ny = y + dy[i];
            if ((nx > 0 && nx <= size) && (ny > 0 && ny <= size)) {
                count++;
                opt.add(new int[]{nx, ny}); 
            }
        }
        pw.println(count);
        for (int[] t: opt) {
            pw.println(t[0] + " " + t[1]);
        }
        pw.flush(); 
    }
}
