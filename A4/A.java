import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class A {
public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int nodes = Integer.parseInt(st.nextToken());
        int edges = Integer.parseInt(st.nextToken()); 
        int[][] arr = new int[nodes][nodes];
        for(int i = 0; i < edges; i++) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken()) - 1;
            int y = Integer.parseInt(st.nextToken()) - 1;
            int z = Integer.parseInt(st.nextToken());
            arr[x][y]=z;
        }
        for(int i = 0; i < nodes; i++) {
            for(int j = 0; j < nodes; j++) {
                pw.print(arr[i][j]+" ");
            }
            pw.println();
        }
        pw.flush();
    } 
}
