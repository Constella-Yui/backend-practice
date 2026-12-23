package leetcode.d1;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

/**
 * 1. 两数之和（Easy）
 * https://leetcode.cn/problems/two-sum/
 *
 * 核心思路：哈希存「值 -> 下标」，先查后存，避免用同一个元素
 * 易错点：先查后存；返回值顺序不限
 * 复杂度目标：时间 O(n)，空间 O(n)
 */
public class TwoSum {

    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int res=target-nums[i];
            if(map.containsKey(res)){
                return new int[]{i,map.get(res)};
            }
            map.put(nums[i],i);
        }
        return null;
    }

    private static int passed = 0;
    private static int failed = 0;

    /** 返回顺序不限：[0,1] 和 [1,0] 都算对 */
    private static boolean samePair(int[] a, int[] b) {
        if (a == null || b == null || a.length != b.length || a.length != 2) return false;
        return (a[0] == b[0] && a[1] == b[1]) || (a[0] == b[1] && a[1] == b[0]);
    }

    private static void test(String name, int[] expected, Supplier<int[]> call) {
        try {
            int[] actual = call.get();
            if (samePair(actual, expected)) {
                passed++;
                System.out.println("PASS  " + name + " -> " + Arrays.toString(actual));
            } else {
                failed++;
                System.out.println("FAIL  " + name + " -> 实际 " + Arrays.toString(actual)
                        + "，期望 " + Arrays.toString(expected));
            }
        } catch (UnsupportedOperationException e) {
            System.out.println("TODO  " + name + "（" + e.getMessage() + "）");
        } catch (Exception e) {
            failed++;
            System.out.println("ERROR " + name + " : " + e);
        }
    }

    public static void main(String[] args) {
        TwoSum s = new TwoSum();
        test("示例 1", new int[]{0, 1}, () -> s.twoSum(new int[]{2, 7, 11, 15}, 9));
        test("示例 2", new int[]{1, 2}, () -> s.twoSum(new int[]{3, 2, 4}, 6));
        test("示例 3（相同元素）", new int[]{0, 1}, () -> s.twoSum(new int[]{3, 3}, 6));
        test("边界：含负数", new int[]{2, 4}, () -> s.twoSum(new int[]{-1, -2, -3, -4, -5}, -8));
        System.out.println("结果：通过 " + passed + " / " + (passed + failed) + "（TODO 不计入）");
    }
}
