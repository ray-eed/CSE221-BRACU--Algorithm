import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;
public class B {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int loop1 = Integer.parseInt(st.nextToken());
        int loop2 = Integer.parseInt(st.nextToken());
        int target = Integer.parseInt(st.nextToken());
        int[] arr1 = new int[loop1];
        int[] arr2 = new int[loop2];
        st = new StringTokenizer(br.readLine());
        for(int i=0;i<loop1;i++){
            arr1[i] = Integer.parseInt(st.nextToken());
        }
        st = new StringTokenizer(br.readLine());
        for(int i=0;i<loop2;i++){
            arr2[i] = Integer.parseInt(st.nextToken());
        }
        int a = 0;
        int b = arr2.length-1;
        int min = Integer.MAX_VALUE;
        int x = 0;
        int y = 0;
        while(a < arr1.length && b >= 0){
            int sum = arr1[a] + arr2[b];
            int diff = Math.abs(sum-target);
            if(diff<min) {
                min = diff;
                x = a;
                y = b;
            }
            if(sum==target) break;
            else if(sum<target) a++;
            else b--;
        }
        pw.println((x+1)+" "+(y+1));
        pw.flush();
    }
}
