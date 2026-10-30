import java.io.*;
import java.util.StringTokenizer;
public class F {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int x = Integer.parseInt(br.readLine().trim());
        int[] arr = new int[x];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < x; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        boolean isSorted = true;
        while (isSorted) {
            isSorted = false;
            for (int i = 0; i < x - 1; i++) {
                if (arr[i] > arr[i + 1] && arr[i] % 2 == arr[i + 1] % 2) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                    isSorted = true;
                }
            }
        }
        for (int i = 0; i < x; i++) {
            pw.print(arr[i]);
            if (i < x - 1) {
                pw.print(" ");
            }
        }
        pw.println();
        pw.flush();
    }
}
