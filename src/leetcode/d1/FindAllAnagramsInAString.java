package leetcode.d1;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

/**
 * 438. 找到字符串中所有字母异位词（Medium）
 * https://leetcode.cn/problems/find-all-anagrams-in-a-string/
 *
 * 核心思路：定长滑动窗口 + 26 位计数数组
 * 易错点：窗口进出计数要同步；p 比 s 长时直接返回空；返回下标按升序
 * 复杂度目标：时间 O(n + m)，空间 O(1)（26 个字母）
 */
public class FindAllAnagramsInAString {

    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<>();
        int n=s.length(),m=p.length();
        if(m>n)return ans;
        int[][] arr=new int[n+1][26];
        int[] cnt=new int[26];
        for(char c:p.toCharArray()){cnt[c-'a']++;}
        for(int i=1;i<=n;i++){
            char c=s.charAt(i-1);
            arr[i][c-'a']++;
            for(int j=0;j<26;j++){
                arr[i][j]+=arr[i-1][j];
            }
        }
        for(int i=1;i+m-1<=n;i++){
            boolean flag=true;
            for(int j=0;j<26;j++){
                if(arr[i+m-1][j]-arr[i-1][j]!=cnt[j])flag=false;
            }
            if(flag){ans.add(i-1);}
        }
        return ans;
    }

    private static int passed = 0;
    private static int failed = 0;

    private static void test(String name, List<Integer> expected, Supplier<List<Integer>> call) {
        try {
            List<Integer> actual = call.get();
            if (expected.equals(actual)) {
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
        FindAllAnagramsInAString s = new FindAllAnagramsInAString();
        test("示例 1", List.of(0, 6), () -> s.findAnagrams("cbaebabacd", "abc"));
        test("示例 2", List.of(0, 1, 2), () -> s.findAnagrams("abab", "ab"));
        test("边界：p 比 s 长", List.of(), () -> s.findAnagrams("a", "aa"));
        test("窗口在末尾", List.of(1), () -> s.findAnagrams("baa", "aa"));
        test("完全匹配", List.of(0), () -> s.findAnagrams("aa", "aa"));
        System.out.println("结果：通过 " + passed + " / " + (passed + failed) + "（TODO 不计入）");
    }
}
