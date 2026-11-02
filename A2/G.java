
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class G {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int loop = Integer.parseInt(st.nextToken());
        int target = Integer.parseInt(st.nextToken());
        long[] arr = new long[loop];
        st = new StringTokenizer(br.readLine());
        long low = 0;
        long high = 0;
        for (int i = 0; i < loop; i++) {
            arr[i] = Long.parseLong(st.nextToken());
            if (arr[i] > low) {
                low = arr[i];
            }
            high += arr[i];
        }
        long ans = high;
        while (low <= high) {
            long mid = low + (high - low) / 2;
            long sum = 0;
            int count = 1;
            for (int i = 0; i < loop; i++) {
                if (sum + arr[i] <= mid) {
                    sum += arr[i];
                } else {
                    count++;
                    sum = arr[i];
                }
            }
            if (count <= target) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        pw.println(ans);
        pw.flush();
    }
}
