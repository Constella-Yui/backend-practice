package leetcode.d1;

import java.util.HashMap;
import java.util.Map;
import java.util.function.IntSupplier;

/**
 * 128. 最长连续序列（Medium）
 * https://leetcode.cn/problems/longest-consecutive-sequence/
 *
 * 核心思路：全部入 Set，只从 x-1 不存在的数（起点）开始向后扩展
 * 易错点：必须判起点，否则退化为 O(n^2)；去重；元素可重复、可为负
 * 复杂度目标：时间 O(n)，空间 O(n)
 */
public class LongestConsecutiveSequence {

    public int longestConsecutive(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int num:nums) map.put(num,1);
        int ans=0;
        for(int num:nums){
            if(map.get(num)==1){
                map.put(num,0);
                int l=num,r=num;
                while(map.containsKey(l-1)){map.put(--l,0);}
                while(map.containsKey(r+1)){map.put(++r,0);}
                ans=Math.max(ans,r-l+1);
            }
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
        LongestConsecutiveSequence s = new LongestConsecutiveSequence();
        test("示例 1", 4, () -> s.longestConsecutive(new int[]{100, 4, 200, 1, 3, 2}));
        test("示例 2", 9, () -> s.longestConsecutive(new int[]{0, 3, 7, 2, 5, 8, 4, 6, 0, 1}));
        test("边界：空数组", 0, () -> s.longestConsecutive(new int[]{}));
        test("重复元素", 3, () -> s.longestConsecutive(new int[]{1, 2, 0, 1}));
        test("单个元素", 1, () -> s.longestConsecutive(new int[]{5}));
        test("全负数", 3, () -> s.longestConsecutive(new int[]{-1, -2, -3}));
        System.out.println("结果：通过 " + passed + " / " + (passed + failed) + "（TODO 不计入）");
    }
}
