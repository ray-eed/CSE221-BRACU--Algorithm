import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class E {
    static long mod;
    public static long[] multiply(long a, long n) {
        if (n == 0) return new long[]{1, 0};

        long half[] = multiply(a, n/2);
        long x = half[0];
        long y = half[1];

        long newX = (x*x)%mod;
        long newY = (y*(1+x)%mod)% mod;

        if (n % 2 == 1) {
            newX = (newX*a)%mod;
            newY = (newY*a+a)%mod;
        }

        return new long[]{newX, newY};
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        int loop = Integer.parseInt(br.readLine());
        for (int i=0;i<loop;i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            long x = Long.parseLong(st.nextToken());
            long y = Long.parseLong(st.nextToken());
            mod = Long.parseLong(st.nextToken());
            pw.println(multiply(x, y)[1]);
        }
        pw.flush();
    }
}