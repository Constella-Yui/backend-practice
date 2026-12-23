package leetcode.d1;

import java.util.Arrays;
import java.util.function.Supplier;

/**
 * 283. 移动零（Easy）
 * https://leetcode.cn/problems/move-zeroes/
 *
 * 核心思路：快慢指针，非零元素往前挪，最后把慢指针之后补零
 * 易错点：原地修改、保持非零元素的相对顺序
 * 复杂度目标：时间 O(n)，空间 O(1)
 */
public class MoveZeroes {

    public void moveZeroes(int[] nums) {
        int l=0,r=0;
        while(r<nums.length){
            while(r+1<nums.length&&nums[r]==0){r++;}
            nums[l++]=nums[r++];
        }
        while(l<nums.length){
            nums[l++]=0;
        }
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
        MoveZeroes s = new MoveZeroes();
        test("示例 1", new int[]{1, 3, 12, 0, 0}, () -> {
            int[] a = {0, 1, 0, 3, 12};
            s.moveZeroes(a);
            return a;
        });
        test("示例 2", new int[]{0}, () -> {
            int[] a = {0};
            s.moveZeroes(a);
            return a;
        });
        test("边界：没有零", new int[]{1, 2, 3}, () -> {
            int[] a = {1, 2, 3};
            s.moveZeroes(a);
            return a;
        });
        test("边界：全是零", new int[]{0, 0}, () -> {
            int[] a = {0, 0};
            s.moveZeroes(a);
            return a;
        });
        test("前导零", new int[]{1, 0, 0}, () -> {
            int[] a = {0, 0, 1};
            s.moveZeroes(a);
            return a;
        });
        System.out.println("结果：通过 " + passed + " / " + (passed + failed) + "（TODO 不计入）");
    }
}
