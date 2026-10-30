import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class D {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int loop = Integer.parseInt(st.nextToken());
        int target = Integer.parseInt(st.nextToken());
        int[] arr = new int[loop];
        st = new StringTokenizer(br.readLine());
        for(int i=0;i<loop;i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }
        int a = 0;
        int b = 0;
        int sum = 0;
        int maxlen = 0;
        while(b<loop){
            sum+=arr[b];
            while(sum>target){
                sum -=arr[a];
                a++;
            }
            int len = b-a+1;
            if(len>maxlen) maxlen = len;
            b++;
        }
        pw.println(maxlen);
        pw.flush();
    }
}
