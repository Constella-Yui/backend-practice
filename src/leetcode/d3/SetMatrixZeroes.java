package leetcode.d3;

import java.util.Arrays;
import java.util.function.Supplier;

/**
 * 73. 矩阵置零（Medium）
 * https://leetcode.cn/problems/set-matrix-zeroes/
 *
 * 核心思路：用第一行和第一列当标记位；先用两个布尔变量记录第一行 / 第一列本身是否有 0，
 *          再遍历其余格子把标记写进第一行 / 第一列，最后根据标记清零，再单独处理第一行 / 第一列
 * 易错点：必须先记录第一行、第一列是否有 0，否则清零时会把标记位本身破坏；注意遍历顺序（从右下往左上清，或先清内部再清边缘）
 * 复杂度目标：时间 O(m * n)，空间 O(1)
 */
// 有必要回看
public class SetMatrixZeroes {

    public void setZeroes(int[][] matrix) {
        int n=matrix.length,m=matrix[0].length;
        boolean rowZero = false;
        boolean colZero = false;
        for(int i=0;i<n;i++){
            if(matrix[i][0]==0){rowZero=true;}
        }
        for(int i=0;i<m;i++){
            if(matrix[0][i]==0){colZero=true;}
        }
        for(int i=1;i<n;i++){
            for(int j=1;j<m;j++){
                if(matrix[i][j]==0){
                    matrix[i][0]=0;
                    matrix[0][j]=0;
                }
            }
        }
        for(int i=1;i<n;i++){
            for(int j=1;j<m;j++){
                if(matrix[i][0]==0||matrix[0][j]==0){
                    matrix[i][j]=0;
                }
            }
        }
        if(rowZero){
            for(int i=0;i<n;i++){
                matrix[i][0]=0;
            }
        }
        if(colZero) {
            for (int i = 0; i < m; i++) {
                matrix[0][i] = 0;
            }
        }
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
        SetMatrixZeroes s = new SetMatrixZeroes();
        test("示例 1", new int[][]{{1, 0, 1}, {0, 0, 0}, {1, 0, 1}}, () -> {
            int[][] a = {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
            s.setZeroes(a);
            return a;
        });
        test("示例 2（0 在第一行 / 最后一列）", new int[][]{{0, 0, 0, 0}, {0, 4, 5, 0}, {0, 3, 1, 0}}, () -> {
            int[][] a = {{0, 1, 2, 0}, {3, 4, 5, 2}, {1, 3, 1, 5}};
            s.setZeroes(a);
            return a;
        });
        test("没有 0", new int[][]{{1, 2}, {3, 4}}, () -> {
            int[][] a = {{1, 2}, {3, 4}};
            s.setZeroes(a);
            return a;
        });
        test("单元素 0", new int[][]{{0}}, () -> {
            int[][] a = {{0}};
            s.setZeroes(a);
            return a;
        });
        test("0 在左上角（第一行第一列同时清零）", new int[][]{{0, 0, 0}, {0, 8, 9}, {0, 11, 12}}, () -> {
            int[][] a = {{0, 5, 6}, {7, 8, 9}, {10, 11, 12}};
            s.setZeroes(a);
            return a;
        });
        test("单行", new int[][]{{0, 0, 0}}, () -> {
            int[][] a = {{1, 0, 2}};
            s.setZeroes(a);
            return a;
        });
        System.out.println("结果：通过 " + passed + " / " + (passed + failed) + "（TODO 不计入）");
    }
}
