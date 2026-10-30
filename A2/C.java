import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;
public class C {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st;
        int loop1 = Integer.parseInt(br.readLine());
        int[] arr1 = new int[loop1];
        st=new StringTokenizer(br.readLine());
        for(int i=0;i<loop1;i++){
            arr1[i] = Integer.parseInt(st.nextToken());
        }
        int loop2 = Integer.parseInt(br.readLine());
        int[] arr2 = new int[loop2];
        st = new StringTokenizer(br.readLine());
        for(int i=0;i<loop2;i++){
            arr2[i] = Integer.parseInt(st.nextToken());
        }
        int m = loop1+loop2;
        int[] res = new int[m];
        int a = 0;
        int b = 0;
        int c = 0;
        while(a < loop1 && b < loop2){
            if(arr1[a]<=arr2[b]){
                res[c] = arr1[a];
                a++;
            }
            else{
                res[c] = arr2[b];
                b++;
            }
            c++;
        }
        while(a<loop1){
            res[c] = arr1[a];
            a++;
            c++;
        }
        while(b<loop2){
            res[c] = arr2[b];
            b++;
            c++;
        }
        for(int i=0;i<m;i++){
            pw.print(res[i]+" ");
        }
        pw.println();
        pw.flush();
    }
}
