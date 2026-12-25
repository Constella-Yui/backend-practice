package leetcode.d3;

import java.util.function.Supplier;

/**
 * 240. 搜索二维矩阵 II（Medium）—— Day 3 计划加餐
 * https://leetcode.cn/problems/search-a-2d-matrix-ii/
 *
 * 核心思路：从右上角出发：当前值 > target 就往左走（col--），< target 就往下走（row++），相等返回 true
 * 易错点：起点用右上角（或左下角），不要用左上角；用 0 / m / n 这类开区间写法时循环条件是 row < m && col >= 0
 * 复杂度目标：时间 O(m + n)，空间 O(1)
 */
public class SearchA2dMatrixIi {

    public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;
        int cx=0,cy=m-1;
        while(cx<=n-1&&cy>=0){
            if(matrix[cx][cy]==target){return true;}
            else if(matrix[cx][cy]<target) cx++;
            else cy--;
        }
        return false;
    }

    private static int passed = 0;
    private static int failed = 0;

    private static void test(String name, boolean expected, Supplier<Boolean> call) {
        try {
            boolean actual = call.get();
            if (actual == expected) {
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
        SearchA2dMatrixIi s = new SearchA2dMatrixIi();
        int[][] matrix = {
                {1, 4, 7, 11, 15},
                {2, 5, 8, 12, 19},
                {3, 6, 9, 16, 22},
                {10, 13, 14, 17, 24},
                {18, 21, 23, 26, 30}
        };
        test("示例 1（存在 5）", true, () -> s.searchMatrix(matrix, 5));
        test("示例 2（不存在 20）", false, () -> s.searchMatrix(matrix, 20));
        test("左上角 1", true, () -> s.searchMatrix(matrix, 1));
        test("右下角 30", true, () -> s.searchMatrix(matrix, 30));
        test("比最小值小", false, () -> s.searchMatrix(matrix, 0));
        test("比最大值大", false, () -> s.searchMatrix(matrix, 31));
        test("单元素存在", true, () -> s.searchMatrix(new int[][]{{5}}, 5));
        test("单元素不存在", false, () -> s.searchMatrix(new int[][]{{5}}, 3));
        System.out.println("结果：通过 " + passed + " / " + (passed + failed) + "（TODO 不计入）");
    }
}
