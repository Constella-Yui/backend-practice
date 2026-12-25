package leetcode.d3;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.function.Supplier;

/**
 * 239. 滑动窗口最大值（Hard）
 * https://leetcode.cn/problems/sliding-window-maximum/
 *
 * 核心思路：单调递减双端队列存下标，队头就是当前窗口最大值
 * 易错点：新元素入队前从队尾弹出 <= 它的下标；队头下标过期（<= i - k）要弹出；i >= k - 1 才开始写答案
 * 复杂度目标：时间 O(n)，空间 O(k)
 */
public class SlidingWindowMaximum {

    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> deque = new ArrayDeque<>();
        int n=nums.length;
        int[] res = new int[n-k+1];
        for(int i=0;i<k;i++){
            if(deque.isEmpty()||nums[i]<nums[deque.peekLast()]){
                deque.addLast(i);
            }
            else{
                while(!deque.isEmpty()&&nums[deque.peekLast()]<nums[i]){
                    deque.pollLast();
                }
                deque.addLast(i);
            }
        }
        res[0]=nums[deque.peekFirst()];
        for(int i=k;i<n;i++){
            while(!deque.isEmpty()&&deque.peekFirst()<i+1-k){
                deque.pollFirst();
            }
            while(!deque.isEmpty()&&nums[deque.peekLast()]<nums[i]){
                deque.pollLast();
            }
            deque.addLast(i);
            res[i-k+1]=nums[deque.peekFirst()];
        }
        return res;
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
        SlidingWindowMaximum s = new SlidingWindowMaximum();
        test("示例 1", new int[]{3, 3, 5, 5, 6, 7},
                () -> s.maxSlidingWindow(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3));
        test("单元素", new int[]{1},
                () -> s.maxSlidingWindow(new int[]{1}, 1));
        test("k = n", new int[]{4},
                () -> s.maxSlidingWindow(new int[]{4, 2, 1}, 3));
        test("严格递减", new int[]{5, 4, 3},
                () -> s.maxSlidingWindow(new int[]{5, 4, 3, 2}, 2));
        test("重复元素", new int[]{1, 1, 1},
                () -> s.maxSlidingWindow(new int[]{1, 1, 1, 1}, 2));
        test("含负数", new int[]{7, 7, 7, 6, 6, 6},
                () -> s.maxSlidingWindow(new int[]{-7, -8, 7, 5, 6, 6, -4, 4}, 3));
        System.out.println("结果：通过 " + passed + " / " + (passed + failed) + "（TODO 不计入）");
    }
}
