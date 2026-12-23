package leetcode.d1;

import java.util.function.IntSupplier;

/**
 * 3. 无重复字符的最长子串（Medium）
 * https://leetcode.cn/problems/longest-substring-without-repeating-characters/
 *
 * 核心思路：滑动窗口 + 记录字符最近一次出现的位置
 * 易错点：左指针只能右移（l = max(l, last[c] + 1)）；空串返回 0
 * 复杂度目标：时间 O(n)，空间 O(字符集大小)
 */
public class LongestSubstringWithoutRepeatingCharacters {

    public int lengthOfLongestSubstring(String s) {
        int l=0,r=-1;
        int ans=0;
        int[] cnt=new int[300];
        while(l<s.length()&&r<s.length()){
            while(r+1<s.length()&&cnt[s.charAt(r+1)]==0){
                r++;
                cnt[s.charAt(r)]++;
            }
            ans=Math.max(ans,r-l+1);
            if(r+1==s.length())break;
            while(s.charAt(l)!=s.charAt(r+1)){
                cnt[s.charAt(l++)]--;
            }
            cnt[s.charAt(l++)]--;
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
        LongestSubstringWithoutRepeatingCharacters s = new LongestSubstringWithoutRepeatingCharacters();
        test("示例 1", 3, () -> s.lengthOfLongestSubstring("abcabcbb"));
        test("示例 2", 1, () -> s.lengthOfLongestSubstring("bbbbb"));
        test("示例 3", 3, () -> s.lengthOfLongestSubstring("pwwkew"));
        test("边界：空串", 0, () -> s.lengthOfLongestSubstring(""));
        test("边界：单个空格", 1, () -> s.lengthOfLongestSubstring(" "));
        test("重复字符在窗口中间", 3, () -> s.lengthOfLongestSubstring("dvdf"));
        test("左指针不能回退", 2, () -> s.lengthOfLongestSubstring("abba"));
        System.out.println("结果：通过 " + passed + " / " + (passed + failed) + "（TODO 不计入）");
    }
}
