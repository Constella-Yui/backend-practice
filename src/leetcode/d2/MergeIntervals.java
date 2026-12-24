package leetcode.d2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Supplier;

/**
 * 56. 合并区间（Medium）
 * https://leetcode.cn/problems/merge-intervals/
 *
 * 核心思路：按左端点排序，依次合并；当前区间左端点 <= 已合并区间右端点就扩展右端点
 * 易错点：区间包含关系（如 [1,4] 与 [2,3]）；扩展右端点要取 max，不能直接覆盖；输入不一定有序
 * 复杂度目标：时间 O(n log n)，空间 O(log n) ~ O(n)（排序栈 + 结果）
 */
public class MergeIntervals {

    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparing(a->a[0]));
        List<int[]> ansList = new ArrayList<>();
        ansList.add(intervals[0]);
        for (int i = 1; i < intervals.length; i++) {
            if(intervals[i][0]<=ansList.getLast()[1]){
                ansList.getLast()[1]=Math.max(ansList.getLast()[1],intervals[i][1]);
            }
            else{
                ansList.add(intervals[i]);
            }
        }
        int[][] ans=new int[ansList.size()][2];
        for(int i=0;i<ansList.size();i++){
            ans[i]=ansList.get(i);
        }
        return ans;
    }

    private static int passed = 0;
    private static int failed = 0;

    /** 按左端点排序，消除返回顺序的影响 */
    private static int[][] normalize(int[][] intervals) {
        int[][] copy = new int[intervals.length][];
        for (int i = 0; i < intervals.length; i++) {
            copy[i] = intervals[i].clone();
        }
        Arrays.sort(copy, (a, b) -> Integer.compare(a[0], b[0]));
        return copy;
    }

    private static void test(String name, int[][] expected, Supplier<int[][]> call) {
        try {
            int[][] actual = call.get();
            if (Arrays.deepEquals(normalize(actual), normalize(expected))) {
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
        MergeIntervals s = new MergeIntervals();
        test("示例 1", new int[][]{{1, 6}, {8, 10}, {15, 18}},
                () -> s.merge(new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}}));
        test("示例 2（端点相接）", new int[][]{{1, 5}},
                () -> s.merge(new int[][]{{1, 4}, {4, 5}}));
        test("乱序输入", new int[][]{{0, 4}},
                () -> s.merge(new int[][]{{1, 4}, {0, 4}}));
        test("区间包含", new int[][]{{1, 4}},
                () -> s.merge(new int[][]{{1, 4}, {2, 3}}));
        test("单个区间", new int[][]{{1, 2}},
                () -> s.merge(new int[][]{{1, 2}}));
        test("全部重叠", new int[][]{{1, 10}},
                () -> s.merge(new int[][]{{1, 10}, {2, 3}, {4, 5}, {6, 7}}));
        test("不相邻不合并", new int[][]{{1, 2}, {3, 4}},
                () -> s.merge(new int[][]{{1, 2}, {3, 4}}));
        System.out.println("结果：通过 " + passed + " / " + (passed + failed) + "（TODO 不计入）");
    }
}
