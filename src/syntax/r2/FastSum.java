package syntax.r2;
import java.io.*;
import java.util.*;
public class FastSum {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n=Integer.parseInt(st.nextToken());
        int m=Integer.parseInt(st.nextToken());

        int cnt=0;
        long sum=0;
        String line;
        while(cnt<n&&(line=br.readLine())!=null){
            if(line.isBlank()){continue;}
            st=new StringTokenizer(line);
            while(st.hasMoreTokens()&&cnt<n){
                sum+=Integer.parseInt(st.nextToken());
                cnt++;
            }
        }
        out.println(n+m);
        out.println(sum);
        out.flush();
    }
}
