package leetcode.d1;

import java.util.function.IntSupplier;

/**
 * 53. 最大子数组和（Medium）
 * https://leetcode.cn/problems/maximum-subarray/
 *
 * 核心思路：Kadane，cur = max(x, cur + x)，ans = max(ans, cur)
 * 易错点：全负数时初始化为第一个元素，不能初始化为 0
 * 复杂度目标：时间 O(n)，空间 O(1)
 */
public class MaximumSubarray {

    public int maxSubArray(int[] nums) {
        int n=nums.length;
        int[] dp=new int[n];
        int ans=nums[0];
        dp[0]=nums[0];
        for(int k=1;k<n;k++){
            dp[k]=Math.max(dp[k-1]+nums[k],nums[k]);
            ans=Math.max(ans,dp[k]);
        }
        return ans;
    }

    private static int passed = 0;
    private static int failed = 0;

    private static void test(String name, int expected, IntSupplier call) {
        try {
            int actual = call.getAsInt();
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
        MaximumSubarray s = new MaximumSubarray();
        test("示例 1", 6, () -> s.maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
        test("示例 2", 1, () -> s.maxSubArray(new int[]{1}));
        test("示例 3", 23, () -> s.maxSubArray(new int[]{5, 4, -1, 7, 8}));
        test("边界：全负数", -1, () -> s.maxSubArray(new int[]{-3, -1, -2}));
        test("边界：单个负数", -1, () -> s.maxSubArray(new int[]{-1}));
        System.out.println("结果：通过 " + passed + " / " + (passed + failed) + "（TODO 不计入）");
    }
}
