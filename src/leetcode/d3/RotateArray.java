package leetcode.d3;

import java.util.Arrays;
import java.util.function.Supplier;

/**
 * 189. 轮转数组（Medium）
 * https://leetcode.cn/problems/rotate-array/
 *
 * 核心思路：三次反转（整体反转 → 前 k 个反转 → 后 n-k 个反转）或环状替换
 * 易错点：k 要先对 n 取模；原地修改；注意 k = 0、k = n、k > n 的情况
 * 复杂度目标：时间 O(n)，空间 O(1)
 */
public class RotateArray {

//    public void rotate(int[] nums, int k) {
//        int n = nums.length;
//        int[] cur=new int[2*n];
//        k%=n;
//        for(int i=0;i<n;i++)cur[i]=cur[i+n]=nums[i];
//        for(int i=0;i<n;i++)nums[i]=cur[i+n-k];
//    }
//  方法二：
    public void rotate(int[] nums,int k){
        int n=nums.length;
        k%=n;
        reverse(nums,0,n-1);
        reverse(nums,0,k-1);
        reverse(nums,k,n-1);
    }
    public void reverse(int[] nums,int start,int end){
        while(start<end){
            int temp=nums[start];
            nums[start++]=nums[end];
            nums[end--]=temp;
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
        RotateArray s = new RotateArray();
        test("示例 1", new int[]{5, 6, 7, 1, 2, 3, 4}, () -> {
            int[] a = {1, 2, 3, 4, 5, 6, 7};
            s.rotate(a, 3);
            return a;
        });
        test("示例 2（含负数）", new int[]{3, 99, -1, -100}, () -> {
            int[] a = {-1, -100, 3, 99};
            s.rotate(a, 2);
            return a;
        });
        test("k = 0", new int[]{1, 2, 3}, () -> {
            int[] a = {1, 2, 3};
            s.rotate(a, 0);
            return a;
        });
        test("k = n", new int[]{1, 2, 3}, () -> {
            int[] a = {1, 2, 3};
            s.rotate(a, 3);
            return a;
        });
        test("k > n", new int[]{2, 1}, () -> {
            int[] a = {1, 2};
            s.rotate(a, 5);
            return a;
        });
        test("单元素", new int[]{1}, () -> {
            int[] a = {1};
            s.rotate(a, 1);
            return a;
        });
        System.out.println("结果：通过 " + passed + " / " + (passed + failed) + "（TODO 不计入）");
    }
}
