import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;


public class H {
    static int[] PostOrder;
    static int[] PreOrder;
    static int[] InOrder;
    static int loop;
    static int index;
    static int preindex;

    public static void calc(int x,int y){
        if(x>y) return ;
        int root = PostOrder[index--];
        int loc = x;
        for (int i=x;i<=y;i++){
            if(InOrder[i]==root){
                loc = i;
                break;
            }
        }
        calc(loc+1,y);
        calc(x,loc-1);
        PreOrder[preindex++] = root;

    }
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int loop = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        InOrder = new int[loop];
        PostOrder = new int[loop];
        PreOrder = new int[loop];
        index = loop - 1;
        for(int i=0;i<loop;i++){
            InOrder[i] = Integer.parseInt(st.nextToken());
        }
        st = new StringTokenizer(br.readLine());
        for(int i=0;i<loop;i++){
            PostOrder[i] = Integer.parseInt(st.nextToken());
        }
        calc(0, loop-1);
        for(int i=loop-1;i>=0;i--){
            pw.print(PreOrder[i]+" ");
        }
        pw.println();
        pw.flush();;
    }
}
