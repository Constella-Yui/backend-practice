package leetcode.d1;

import java.util.function.IntSupplier;
//需回看
/**
 * 11. 盛最多水的容器（Medium）
 * https://leetcode.cn/problems/container-with-most-water/
 *
 * 核心思路：对撞双指针，每次移动较矮的一侧
 * 易错点：移动长板不会更优（宽度变小且高度受短板限制）
 * 复杂度目标：时间 O(n)，空间 O(1)
 */
public class ContainerWithMostWater {

    public int maxArea(int[] height) {
        int l=0,r=height.length-1;
        int ans=Integer.MIN_VALUE;
        while(l<r){
            ans=Math.max(ans,Math.min(height[l],height[r])*(r-l));
            if(height[l]<height[r])l++;
            else r--;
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
        ContainerWithMostWater s = new ContainerWithMostWater();
        test("示例 1", 49, () -> s.maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}));
        test("示例 2", 1, () -> s.maxArea(new int[]{1, 1}));
        test("两端最高", 16, () -> s.maxArea(new int[]{4, 3, 2, 1, 4}));
        test("边界：三个元素", 2, () -> s.maxArea(new int[]{1, 2, 1}));
        System.out.println("结果：通过 " + passed + " / " + (passed + failed) + "（TODO 不计入）");
    }
}
