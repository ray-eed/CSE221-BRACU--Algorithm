import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class B{
    public static void mergeSort(int arr[], int x, int y) {
        if (x >= y) return;
        int mid = x + (y - x) / 2;
        mergeSort(arr, x, mid);
        mergeSort(arr, mid + 1, y);
        merge(arr, x, mid, y);
    }
    static long count = 0;
    public static void merge(int arr[], int x, int mid, int y) {
        int split = mid + 1;
        while (split <= y && arr[split] < 0) {
            split++;
        }
        int neg = split - 1;
        int pos = split;
        for (int i = x; i <= mid; i++) {
            while (neg >= mid + 1 && (long) arr[neg] * arr[neg] < arr[i]) {
                neg--;
            }
            while (pos <= y && (long) arr[pos] * arr[pos] < arr[i]) {
                pos++;
            }
            count += (split - 1 - neg) + (pos - split);
        }
        int temp[] = new int[y - x + 1];
        int i = x;
        int j = mid + 1;
        int k = 0;
        while (i <= mid && j <= y) {
            if (arr[i] < arr[j]) {
                temp[k++] = arr[i++];
            } 
            else {
                temp[k++] = arr[j++];
            }
        }
        while (i <= mid) {
            temp[k++] = arr[i++];
        }
        while (j <= y) {
            temp[k++] = arr[j++];
        }
        for (k = 0, i = x; k < temp.length; k++, i++) {
            arr[i] = temp[k];
        }
    }
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int loop = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        int arr[] = new int[loop];
        for (int i = 0; i < loop; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        mergeSort(arr, 0, loop - 1);
        pw.println(count);
        pw.flush();
    }
}
