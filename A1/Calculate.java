import java.io.*;
import java.util.*;

public class Calculate {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;
        int tc = Integer.parseInt(br.readLine());
        while (tc-- > 0) {
          st = new StringTokenizer(br.readLine());
          st.nextToken();
            long a = Long.parseLong(st.nextToken());
            String op = st.nextToken();
            long b = Long.parseLong(st.nextToken());
            switch (op) {
                case "+":
                    pw.println(a + b);
                    break;
                case "-":
                    pw.println(a - b);
                    break;
                case "*":
                    pw.println(a * b);
                    break;
                case "/":
                    pw.println((double) a / b);
                    break;
                case "%":
                    pw.println(a % b);
                    break;
                case "&":
                    pw.println(a & b);
                    break;
                case "|":
                    pw.println(a | b);
                    break;
                case "^":
                    pw.println(a ^ b);
                    break;
                case "<<":
                    pw.println(a << b);
                    break;
                case ">>":
                    pw.println(a >> b);
                    break;

                default:
                    break;
            }
        }
        pw.flush();
        pw.close();
        br.close();
    }
}