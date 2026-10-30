import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class A {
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
        int b = arr.length-1;
        boolean flag = false;
        while(a<b){
            int sum = arr[a] + arr[b];
            if(sum==target){pw.println((a+1)+" "+(b+1)); flag = true; break;}
            else if(sum>target) b--;
            else a++;
        }
        if(!flag) pw.println("-1");
        pw.flush();
    }
}