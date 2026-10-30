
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
        int[] arr = new int[loop];
        st = new StringTokenizer(br.readLine());
        int low = 0;
        int high = 0;
        for (int i = 0; i < loop; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            if (arr[i] > low) {
                low = arr[i];
            }
            high += arr[i];
        }
        int ans = high;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int sum = 0;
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
