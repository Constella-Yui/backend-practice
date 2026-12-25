package leetcode.d3;

import java.util.Arrays;
import java.util.function.Supplier;

/**
 * 238. 除自身以外数组的乘积（Medium）
 * https://leetcode.cn/problems/product-of-array-except-self/
 *
 * 核心思路：answer[i] = 左侧所有元素乘积 × 右侧所有元素乘积；先从左到右把前缀积写进 answer，再从右到左用滚动后缀积乘上去
 * 易错点：不能用除法（有 0 时失效）；后缀积用一个变量滚动；O(1) 额外空间（输出数组不计）
 * 复杂度目标：时间 O(n)，空间 O(1)（不含输出数组）
 */
public class ProductOfArrayExceptSelf {

    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int[] ans=new int[n];
        int pre=1,suf=1;
        for(int i=0;i<n;i++){
            ans[i]=pre;
            pre*=nums[i];
        }
        for(int i=n-1;i>=0;i--){
            ans[i]*=suf;
            suf*=nums[i];
        }
        return ans;
    }

    private static int passed = 0;
    private static int failed = 0;

    private static void test(String name, int[] expected, Supplier<int[]> call) {
        try {
            int[] actual = call.get();
            if (Arrays.equals(actual, expected)) {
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
        ProductOfArrayExceptSelf s = new ProductOfArrayExceptSelf();
        test("示例 1", new int[]{24, 12, 8, 6},
                () -> s.productExceptSelf(new int[]{1, 2, 3, 4}));
        test("示例 2（含 0 和负数）", new int[]{0, 0, 9, 0, 0},
                () -> s.productExceptSelf(new int[]{-1, 1, 0, -3, 3}));
        test("两个 0", new int[]{0, 0},
                () -> s.productExceptSelf(new int[]{0, 0}));
        test("两元素", new int[]{3, 2},
                () -> s.productExceptSelf(new int[]{2, 3}));
        test("全负数", new int[]{-2, -1},
                () -> s.productExceptSelf(new int[]{-1, -2}));
        test("单元素", new int[]{1},
                () -> s.productExceptSelf(new int[]{5}));
        System.out.println("结果：通过 " + passed + " / " + (passed + failed) + "（TODO 不计入）");
    }
}
