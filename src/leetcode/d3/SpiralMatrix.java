package leetcode.d3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

/**
 * 54. 螺旋矩阵（Medium）
 * https://leetcode.cn/problems/spiral-matrix/
 *
 * 核心思路：维护上、下、左、右四个边界，按「上 → 右 → 下 → 左」一圈一圈模拟
 * 易错点：每走完一条边就要收缩对应边界并在两条边之间检查 top <= bottom / left <= right，否则单行或单列会重复输出
 * 复杂度目标：时间 O(m * n)，空间 O(1)（不含输出）
 */
public class SpiralMatrix {
    static int[][] dir={{0,-1},{-1,0},{0,1},{1,0}};
    public List<Integer> spiralOrder(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        int[][] vis=new int[n][m];
        List<Integer> ans=new ArrayList<>();
        dfs(matrix,vis,ans,0,0,2,n,m);
        return ans;
    }
    public void dfs(int[][] matrix,int[][] vis,List<Integer> ans,int i,int j,int k,int n,int m){
        ans.add(Integer.valueOf(matrix[i][j]));
        vis[i][j]=1;
        int nx=i+dir[k][0],ny=j+dir[k][1];
        if(nx<0||nx>=n||ny<0||ny>=m||vis[nx][ny]==1){
            k=(k+1)%4;
            nx=i+dir[k][0];
            ny=j+dir[k][1];
        }
        if(nx<0||nx>=n||ny<0||ny>=m||vis[nx][ny]==1)return;
        if(vis[nx][ny]==0)dfs(matrix,vis,ans,nx,ny,k,n,m);
    }
    private static int passed = 0;
    private static int failed = 0;

    private static void test(String name, List<Integer> expected, Supplier<List<Integer>> call) {
        try {
            List<Integer> actual = call.get();
            if (expected.equals(actual)) {
                passed++;
                System.out.println("PASS  " + name + " -> " + actual);
            } else {
                failed++;
                System.out.println("FAIL  " + name + " -> 实际 " + actual + "，期望 " + expected);
            }
        } catch (UnsupportedOperationException e) {
            System.out.println("TODO  " + name + "（" + e.getMessage() + "）");
        } catch (Exception e) {
            failed++;
            System.out.println("ERROR " + name + " : " + e);
        }
    }

    public static void main(String[] args) {
        SpiralMatrix s = new SpiralMatrix();
        test("示例 1（3x3）", List.of(1, 2, 3, 6, 9, 8, 7, 4, 5),
                () -> s.spiralOrder(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}));
        test("示例 2（3x4）", List.of(1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7),
                () -> s.spiralOrder(new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}}));
        test("单行", List.of(1, 2, 3, 4),
                () -> s.spiralOrder(new int[][]{{1, 2, 3, 4}}));
        test("单列", List.of(1, 2, 3),
                () -> s.spiralOrder(new int[][]{{1}, {2}, {3}}));
        test("单元素", List.of(7),
                () -> s.spiralOrder(new int[][]{{7}}));
        test("2x2", List.of(1, 2, 4, 3),
                () -> s.spiralOrder(new int[][]{{1, 2}, {3, 4}}));
        test("2x3（含负数）", List.of(2, 5, 8, -1, 0, 4),
                () -> s.spiralOrder(new int[][]{{2, 5, 8}, {4, 0, -1}}));
        System.out.println("结果：通过 " + passed + " / " + (passed + failed) + "（TODO 不计入）");
    }
}
