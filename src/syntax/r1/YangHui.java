package syntax.r1;

import java.util.Arrays;

//不规则数组声明方法：先声明行数，之后每一行独立new
public class YangHui {
    public static int[][] generate(int n){
        if(n<=0){
            return new int[0][0];
        }
        int[][] ans=new int[n][];
        for(int i=0;i<n;i++){
            ans[i]=new int[i+1];
            ans[i][0]=ans[i][i]=1;
            for(int j=1;j<i;j++){
                ans[i][j]=ans[i-1][j]+ans[i-1][j-1];
            }
        }
        return ans;
    }
    //Arrays.deepToString方法可以递归输出多层数组
    public static void main(String[] args) {
        int n=5;
        int[][] ans=generate(n);
        System.out.println(Arrays.deepToString(ans));
    }
}
