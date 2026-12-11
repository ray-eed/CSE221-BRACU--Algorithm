
import java.io.*;
import java.util.*;

public class H {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static PrintWriter pw = new PrintWriter(System.out);
    static StringTokenizer st;
    static int nextInt() throws IOException {while (st == null || !st.hasMoreTokens()) {st = new StringTokenizer(br.readLine());} return Integer.parseInt(st.nextToken());}

    public static void main(String[] args) throws IOException {
        st = new StringTokenizer(br.readLine());
        int r = nextInt();
        int c = nextInt();

        char[][] grid = new char[r][c];
        boolean[][] visited = new boolean[r][c];

        for (int i = 0; i < r; i++) {
            grid[i] = br.readLine().trim().toCharArray();
        }

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        int[] stack = new int[r * c];
        int maxDiamonds = 0;

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (grid[i][j] != '#' && !visited[i][j]) {
                    int top = 0;
                    int diamonds = 0;

                    stack[top++] = i * c + j;
                    visited[i][j] = true;

                    while (top > 0) {
                        int current = stack[--top];

                        int row = current / c;
                        int col = current % c;

                        if (grid[row][col] == 'D') {
                            diamonds++;
                        }

                        for (int k = 0; k < 4; k++) {
                            int nr = row + dr[k];
                            int nc = col + dc[k];

                            if (nr >= 0 && nr < r && nc >= 0 && nc < c) {
                                if (grid[nr][nc] != '#' && !visited[nr][nc]) {
                                    visited[nr][nc] = true;
                                    stack[top++] = nr * c + nc;
                                }
                            }
                        }
                    }

                    maxDiamonds = Math.max(maxDiamonds, diamonds);
                }
            }
        }

        pw.println(maxDiamonds);
        pw.flush();
    }
}
