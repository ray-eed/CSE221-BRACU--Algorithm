import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;


public class G {
    static int[] PreOrder;
    static int[] InOrder;
    static int loop;
    static int index;

    public static void calc(int x,int y){
        if(x>y) return ;
        int root = PreOrder[index++];
        int loc = x;
        for (int i=x;i<=y;i++){
            if(InOrder[i]==root){
                loc = i;
                break;
            }
        }
        calc(x,loc-1);
        calc(loc+1,y);
        System.out.print(root+" ");

    }
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int loop = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        InOrder = new int[loop];
        for(int i=0;i<loop;i++){
            InOrder[i] = Integer.parseInt(st.nextToken());
        }
        st = new StringTokenizer(br.readLine());
        PreOrder = new int[loop];
        for(int i=0;i<loop;i++){
            PreOrder[i] = Integer.parseInt(st.nextToken());
        }
        calc(0, loop-1);
    }
}