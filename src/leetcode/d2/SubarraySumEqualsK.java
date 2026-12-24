package leetcode.d2;

import java.util.HashMap;
import java.util.Map;
import java.util.function.IntSupplier;

/**
 * 560. 和为 K 的子数组（Medium）
 * https://leetcode.cn/problems/subarray-sum-equals-k/
 *
 * 核心思路：前缀和 + 哈希计数：遍历时统计「当前前缀和 - k」出现过几次
 * 易错点：遍历前先 put(0, 1)，否则从下标 0 开始的子数组会漏；数组含负数，不能用滑动窗口
 * 复杂度目标：时间 O(n)，空间 O(n)
 */
public class SubarraySumEqualsK {

    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int ans = 0;
        for(int i = 0; i < nums.length; i++){
            if(i>0)nums[i]+=nums[i-1];
            ans+=map.getOrDefault(nums[i]-k,0);
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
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
        SubarraySumEqualsK s = new SubarraySumEqualsK();
        test("示例 1", 2, () -> s.subarraySum(new int[]{1, 1, 1}, 2));
        test("示例 2", 2, () -> s.subarraySum(new int[]{1, 2, 3}, 3));
        test("示例 3（含负数）", 4, () -> s.subarraySum(new int[]{3, 4, 7, 2, -3, 1, 4, 2}, 7));
        test("含负数：k = 0", 3, () -> s.subarraySum(new int[]{1, -1, 0}, 0));
        test("全零：k = 0", 6, () -> s.subarraySum(new int[]{0, 0, 0}, 0));
        test("无解", 0, () -> s.subarraySum(new int[]{1, 2}, 4));
        System.out.println("结果：通过 " + passed + " / " + (passed + failed) + "（TODO 不计入）");
    }
}
