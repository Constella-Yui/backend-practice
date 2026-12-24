package leetcode.d3;

import java.util.Objects;
import java.util.function.Supplier;

/**
 * 76. 最小覆盖子串（Hard）
 * https://leetcode.cn/problems/minimum-window-substring/
 *
 * 核心思路：滑动窗口 + 需求计数；记录「已满足的字符种类数」，凑齐后收缩左边界并更新答案
 * 易错点：某个字符计数刚好凑齐时种类数才 +1；收缩时先更新答案再左移；t 中可能有重复字符
 * 复杂度目标：时间 O(n + m)，空间 O(字符集)
 */
public class MinimumWindowSubstring {

    public String minWindow(String s, String t) {
        // TODO: 在这里写你的解法
        throw new UnsupportedOperationException("TODO: minWindow");
    }

    private static int passed = 0;
    private static int failed = 0;

    private static void test(String name, String expected, Supplier<String> call) {
        try {
            String actual = call.get();
            if (Objects.equals(actual, expected)) {
                passed++;
                System.out.println("PASS  " + name + " -> \"" + actual + "\"");
            } else {
                failed++;
                System.out.println("FAIL  " + name + " -> 实际 \"" + actual + "\"，期望 \"" + expected + "\"");
            }
        } catch (UnsupportedOperationException e) {
            System.out.println("TODO  " + name + "（" + e.getMessage() + "）");
        } catch (Exception e) {
            failed++;
            System.out.println("ERROR " + name + " : " + e);
        }
    }

    public static void main(String[] args) {
        MinimumWindowSubstring s = new MinimumWindowSubstring();
        test("示例 1", "BANC", () -> s.minWindow("ADOBECODEBANC", "ABC"));
        test("示例 2（单字符）", "a", () -> s.minWindow("a", "a"));
        test("示例 3（t 有重复字符）", "", () -> s.minWindow("a", "aa"));
        test("答案是后缀", "b", () -> s.minWindow("ab", "b"));
        test("多个候选取最短", "cwae", () -> s.minWindow("cabwefgewcwaefgcf", "cae"));
        test("t 比 s 长", "", () -> s.minWindow("a", "bb"));
        test("重复字符", "ab", () -> s.minWindow("aab", "ab"));
        System.out.println("结果：通过 " + passed + " / " + (passed + failed) + "（TODO 不计入）");
    }
}
