import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;
public class F {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int loop = Integer.parseInt(st.nextToken());
        int cl = Integer.parseInt(st.nextToken());
        int[] arr = new int[loop];
        st = new StringTokenizer(br.readLine());
        for(int i=0;i<loop;i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }
         while (cl-- > 0) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            int left = 0;
            int right = loop;
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (arr[mid] >= x) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }
            int first = left;
            left = 0;
            right = loop;
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (arr[mid] > y) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }
            int last = left;

            pw.println(last - first);
        }
        pw.flush();
    }
}
