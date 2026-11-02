import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;


public class C {
    public static long calc(long x,long y){
        long mod = 107;
        long ans = 1;
        x%=mod;
        while(y>0){
            if(y%2==1){
                ans = (ans * x) % mod;
            }
            x = (x*x) % mod;
            y/=2;
        }
        return ans;
    }
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        long base = Long.parseLong(st.nextToken());
        long power = Long.parseLong(st.nextToken());
        pw.println(calc(base, power));
        pw.flush();
    }
}
