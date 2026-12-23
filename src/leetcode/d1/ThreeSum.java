package leetcode.d1;

import java.util.*;
import java.util.function.Supplier;

/**
 * 15. 三数之和（Medium）
 * https://leetcode.cn/problems/three-sum/
 *
 * 核心思路：排序 + 固定一个数 + 对撞双指针
 * 易错点：三处去重（固定数、左指针、右指针），缺一不可；答案三元组顺序不限
 * 复杂度目标：时间 O(n^2)，空间 O(1)（不计返回值）
 */
public class ThreeSum {

    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length-2;i++){
            if(nums[i]>0)break;
            if(i>0&&nums[i]==nums[i-1]){continue;}
            int l=i+1,r=nums.length-1;
            while(l<r){
                int sum=nums[i]+nums[l]+nums[r];
                if(sum==0){
                    List<Integer> list = new ArrayList<>();
                    list.add(nums[i]);
                    list.add(nums[l]);
                    list.add(nums[r]);
                    ans.add(list);
                    while (l < r && nums[l] == nums[l + 1]) l++;
                    while (l < r && nums[r] == nums[r - 1]) r--;
                    l++;
                    r--;
                }
                else if(sum>0){
                    r--;
                }
                else l++;
            }
        }
        return ans;
    }

    private static int passed = 0;
    private static int failed = 0;

    /** 三元组内排序、三元组间排序，消除返回顺序的影响 */
    private static List<List<Integer>> normalize(List<List<Integer>> groups) {
        List<List<Integer>> res = new ArrayList<>();
        for (List<Integer> g : groups) {
            List<Integer> copy = new ArrayList<>(g);
            Collections.sort(copy);
            res.add(copy);
        }
        res.sort((a, b) -> {
            for (int i = 0; i < Math.min(a.size(), b.size()); i++) {
                int c = Integer.compare(a.get(i), b.get(i));
                if (c != 0) return c;
            }
            return Integer.compare(a.size(), b.size());
        });
        return res;
    }

    private static void test(String name, List<List<Integer>> expected, Supplier<List<List<Integer>>> call) {
        try {
            List<List<Integer>> actual = call.get();
            if (normalize(actual).equals(normalize(expected))) {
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
        ThreeSum s = new ThreeSum();
        test("示例 1",
                List.of(List.of(-1, -1, 2), List.of(-1, 0, 1)),
                () -> s.threeSum(new int[]{-1, 0, 1, 2, -1, -4}));
        test("示例 2（无解）",
                List.of(),
                () -> s.threeSum(new int[]{0, 1, 1}));
        test("示例 3（全零）",
                List.of(List.of(0, 0, 0)),
                () -> s.threeSum(new int[]{0, 0, 0}));
        test("多个零（结果去重）",
                List.of(List.of(0, 0, 0)),
                () -> s.threeSum(new int[]{0, 0, 0, 0}));
        test("多组解",
                List.of(List.of(-2, 0, 2), List.of(-2, 1, 1)),
                () -> s.threeSum(new int[]{-2, 0, 1, 1, 2}));
        System.out.println("结果：通过 " + passed + " / " + (passed + failed) + "（TODO 不计入）");
    }
}
