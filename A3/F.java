import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;


public class F {
    static int arr[];
    static StringBuilder sb = new StringBuilder();
    public static void calc(int x,int y){
        if(x>y) return ;
        int mid = x+(y-x)/2;
        sb.append(arr[mid]).append(" ");
        calc(x,mid-1);
        calc(mid+1,y);

    }
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int loop = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        arr = new int[loop];
        for(int i=0;i<loop;i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }
        calc(0, loop-1);
        pw.println(sb.toString().trim());
        pw.flush();
    }
}