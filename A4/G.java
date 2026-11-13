import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class G{
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int row = Integer.parseInt(st.nextToken());
        int col = Integer.parseInt(st.nextToken());
        int kcount = Integer.parseInt(st.nextToken());
        int knights[][] = new int[kcount][2];
        boolean board[][] = new boolean[row + 1][col + 1]; 
        for (int i = 0; i < kcount; i++) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            board[x][y] = true;
            knights[i][0] = x;
            knights[i][1] = y;
        }
        int dx[] = {-2, -2, -1, -1, 1, 1, 2, 2};
        int dy[] = {-1, 1, -2, 2, -2, 2, -1, 1};
        for (int i = 0; i < kcount; i++) {
            int x = knights[i][0];
            int y = knights[i][1];
            for (int j = 0; j < 8; j++) {
                int nx = x + dx[j];
                int ny = y + dy[j];
                if ((nx > 0 && nx <= row) && (ny > 0 && ny <= col)) {
                    if (board[nx][ny]) {
                        pw.println("YES");
                        pw.flush();
                        return;
                    }
                }
            }
        }
        pw.println("NO");
        pw.flush();
    }
}