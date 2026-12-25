package leetcode.d3;

import java.util.Arrays;
import java.util.function.Supplier;

/**
 * 48. 旋转图像（Medium）
 * https://leetcode.cn/problems/rotate-image/
 *
 * 核心思路：顺时针旋转 90° = 先沿主对角线转置（只遍历上三角 swap），再每行水平翻转
 * 易错点：转置时 j 从 i + 1 开始（只遍历上三角），否则交换两次变回原样
 * 复杂度目标：时间 O(n^2)，空间 O(1)
 */
public class RotateImage {

    public void rotate(int[][] matrix) {
        int n=matrix.length;
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i;j++){
                swap(matrix,i,j,n-1-j,n-1-i);
            }
        }
        for(int i=0;i<n/2;i++){
            for(int j=0;j<n;j++){
                swap(matrix,i,j,n-1-i,j);
            }
        }
    }
    public void swap(int[][] matrix,int i,int j,int x,int y){
        int temp=matrix[i][j];
        matrix[i][j]=matrix[x][y];
        matrix[x][y]=temp;
    }
    private static int passed = 0;
    private static int failed = 0;

    private static void test(String name, int[][] expected, Supplier<int[][]> call) {
        try {
            int[][] actual = call.get();
            if (Arrays.deepEquals(actual, expected)) {
                passed++;
                System.out.println("PASS  " + name + " -> " + Arrays.deepToString(actual));
            } else {
                failed++;
                System.out.println("FAIL  " + name + " -> 实际 " + Arrays.deepToString(actual)
                        + "，期望 " + Arrays.deepToString(expected));
            }
        } catch (UnsupportedOperationException e) {
            System.out.println("TODO  " + name + "（" + e.getMessage() + "）");
        } catch (Exception e) {
            failed++;
            System.out.println("ERROR " + name + " : " + e);
        }
    }

    public static void main(String[] args) {
        RotateImage s = new RotateImage();
        test("示例 1（3x3）", new int[][]{{7, 4, 1}, {8, 5, 2}, {9, 6, 3}}, () -> {
            int[][] a = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
            s.rotate(a);
            return a;
        });
        test("示例 2（4x4）", new int[][]{{15, 13, 2, 5}, {14, 3, 4, 1}, {12, 6, 8, 9}, {16, 7, 10, 11}}, () -> {
            int[][] a = {{5, 1, 9, 11}, {2, 4, 8, 10}, {13, 3, 6, 7}, {15, 14, 12, 16}};
            s.rotate(a);
            return a;
        });
        test("2x2", new int[][]{{3, 1}, {4, 2}}, () -> {
            int[][] a = {{1, 2}, {3, 4}};
            s.rotate(a);
            return a;
        });
        test("1x1", new int[][]{{1}}, () -> {
            int[][] a = {{1}};
            s.rotate(a);
            return a;
        });
        System.out.println("结果：通过 " + passed + " / " + (passed + failed) + "（TODO 不计入）");
    }
}
