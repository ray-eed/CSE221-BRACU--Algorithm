import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;


public class D {
    static long MOD = 1000000007L;
    public static class Matrix{
        long r00,r01,r10,r11;
        Matrix(){}
        Matrix (long a11, long a12, long a21, long a22) {
            this.r00 = a11 % MOD;
            this.r01 = a12 % MOD;
            this.r10 = a21 % MOD;
            this.r11 = a22 % MOD;
        }
    }

    public static Matrix multiply(Matrix A, Matrix B) {
        Matrix D = new Matrix();

        D.r00 = (A.r00 * B.r00 + A.r01 * B.r10) % MOD;
        D.r01 = (A.r00 * B.r01 + A.r01 * B.r11) % MOD;
        D.r10 = (A.r10 * B.r00 + A.r11 * B.r10) % MOD;
        D.r11 = (A.r10 * B.r01 + A.r11 * B.r11) % MOD;

        return D;
    }

    public static Matrix calc(Matrix x,long y){
        Matrix ans = new Matrix(1, 0, 0, 1);

        while (y > 0) {
            if (y % 2 == 1) {
                ans = multiply(ans, x);
            }
            x = multiply(x, x);
            y = y / 2;
        }
        return ans;
    }
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        long loop = Long.parseLong(st.nextToken());
        for (int i = 0; i < loop; i++) {
            StringTokenizer st1 = new StringTokenizer(br.readLine());
            Matrix A = new Matrix(
                Long.parseLong(st1.nextToken()),
                Long.parseLong(st1.nextToken()),
                Long.parseLong(st1.nextToken()),
                Long.parseLong(st1.nextToken())
            );
            long X = Long.parseLong(br.readLine());
            Matrix mul = calc(A,X);
            pw.println(mul.r00 + " " + mul.r01);
            pw.println(mul.r10 + " " + mul.r11);
        }
        pw.flush();
    }
}
