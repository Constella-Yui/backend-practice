package leetcode.d1;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;
import java.util.function.IntSupplier;

/**
 * 42. 接雨水（Hard）
 * https://leetcode.cn/problems/trapping-rain-water/
 *
 * 核心思路：对撞双指针维护左右最大高度，移动较矮的一侧；ans += min(leftMax, rightMax) - height[i]
 * 易错点：边界与相等情况（height[l] == height[r] 时可任选一侧移动）
 * 复杂度目标：双指针 时间 O(n)，空间 O(1)
 */
public class TrappingRainWater {

    public int trap(int[] height) {
        Deque<Integer> stack=new ArrayDeque<>();
        stack.push(0);
        int ans=0;
        for(int i=1;i<height.length;i++){
            if(stack.isEmpty()){
                stack.push(i);
                continue;
            }
            int lst=0;
            while(!stack.isEmpty() && height[stack.peek()]<=height[i]){
                ans+=(i-stack.peek()-1)*(height[stack.peek()]-lst);
                lst=height[stack.peek()];
                stack.pop();
            }
            if(!stack.isEmpty()){
                ans+=(i-stack.peek()-1)*(height[i]-lst);
            }
            stack.push(i);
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
        TrappingRainWater s = new TrappingRainWater();
        test("示例 1", 6, () -> s.trap(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}));
        test("示例 2", 9, () -> s.trap(new int[]{4, 2, 0, 3, 2, 5}));
        test("边界：空数组", 0, () -> s.trap(new int[]{}));
        test("边界：单调递增", 0, () -> s.trap(new int[]{1, 2, 3}));
        test("边界：单调递减", 0, () -> s.trap(new int[]{3, 2, 1}));
        test("中间凹陷", 2, () -> s.trap(new int[]{2, 0, 2}));
        System.out.println("结果：通过 " + passed + " / " + (passed + failed) + "（TODO 不计入）");
    }
}
