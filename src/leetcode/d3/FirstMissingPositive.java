package leetcode.d3;

import java.util.function.Supplier;

/**
 * 41. 缺失的第一个正数（Hard）
 * https://leetcode.cn/problems/first-missing-positive/
 *
 * 核心思路：原地哈希，把数值 x（1 <= x <= n）放到下标 x-1 的位置；最后从 0 开始找第一个 nums[i] != i + 1 的位置，答案就是 i + 1
 * 易错点：交换后当前位置可能还不是正确值，要循环 while 而不是 if；循环条件必须有 nums[nums[i] - 1] != nums[i]，否则重复值死循环
 * 复杂度目标：时间 O(n)，空间 O(1)
 */
// 需要回看
public class FirstMissingPositive {

    public int firstMissingPositive(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++){
            int cur=nums[i];
            while(cur>0&&cur<=n&&nums[cur-1]!=cur){
                int nxt=nums[cur-1];
                nums[cur-1]=cur;
                cur=nxt;
            }
        }
        for(int i=0;i<n;i++){
            if(nums[i]==i+1)continue;
            return i+1;
        }
        return n+1;
    }

    private static int passed = 0;
    private static int failed = 0;

    private static void test(String name, int expected, Supplier<Integer> call) {
        try {
            int actual = call.get();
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
        FirstMissingPositive s = new FirstMissingPositive();
        test("示例 1", 3, () -> s.firstMissingPositive(new int[]{1, 2, 0}));
        test("示例 2", 2, () -> s.firstMissingPositive(new int[]{3, 4, -1, 1}));
        test("示例 3", 1, () -> s.firstMissingPositive(new int[]{7, 8, 9, 11, 12}));
        test("单元素 [1]", 2, () -> s.firstMissingPositive(new int[]{1}));
        test("全负数", 1, () -> s.firstMissingPositive(new int[]{-1, -2, 0}));
        test("逆序 [2,1]", 3, () -> s.firstMissingPositive(new int[]{2, 1}));
        test("连续 [1,2,3,4]", 5, () -> s.firstMissingPositive(new int[]{1, 2, 3, 4}));
        test("重复值", 2, () -> s.firstMissingPositive(new int[]{1, 1}));
        test("重复的大值", 1, () -> s.firstMissingPositive(new int[]{2, 2, 2}));
        System.out.println("结果：通过 " + passed + " / " + (passed + failed) + "（TODO 不计入）");
    }
}
