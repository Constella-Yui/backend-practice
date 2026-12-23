package leetcode.d1;

import java.util.*;
import java.util.function.Supplier;

/**
 * 49. 字母异位词分组（Medium）
 * https://leetcode.cn/problems/group-anagrams/
 *
 * 核心思路：排序后的字符串做 key / 26 位计数数组做 key
 * 易错点：key 要不可变；返回分组顺序不限
 * 复杂度目标：时间 O(n * k log k)，空间 O(n * k)，k 为字符串最大长度
 */
public class GroupAnagrams {

    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans = new ArrayList<>();
        Map<String,List<String>> map = new HashMap<>();
        for(String s:strs){
            char[] arr=s.toCharArray();
            Arrays.sort(arr);
            String temp=new String(arr);
            if(!map.containsKey(temp)){
                map.put(temp,new ArrayList<>());
            }
            map.get(temp).add(s);
        }
        for(List<String> list:map.values()){
            ans.add(list);
        }
        return ans;
    }

    private static int passed = 0;
    private static int failed = 0;

    /** 组内排序、组间排序，消除返回顺序的影响 */
    private static List<List<String>> normalize(List<List<String>> groups) {
        List<List<String>> res = new ArrayList<>();
        for (List<String> g : groups) {
            List<String> copy = new ArrayList<>(g);
            Collections.sort(copy);
            res.add(copy);
        }
        res.sort((a, b) -> {
            for (int i = 0; i < Math.min(a.size(), b.size()); i++) {
                int c = a.get(i).compareTo(b.get(i));
                if (c != 0) return c;
            }
            return Integer.compare(a.size(), b.size());
        });
        return res;
    }

    private static void test(String name, List<List<String>> expected, Supplier<List<List<String>>> call) {
        try {
            List<List<String>> actual = call.get();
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
        GroupAnagrams s = new GroupAnagrams();
        test("示例 1",
                List.of(List.of("bat"), List.of("nat", "tan"), List.of("ate", "eat", "tea")),
                () -> s.groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"}));
        test("示例 2（空串）",
                List.of(List.of("")),
                () -> s.groupAnagrams(new String[]{""}));
        test("示例 3（单个字符串）",
                List.of(List.of("a")),
                () -> s.groupAnagrams(new String[]{"a"}));
        test("多个异位词组",
                List.of(List.of("ab", "ba"), List.of("abc", "bca", "cab")),
                () -> s.groupAnagrams(new String[]{"ab", "ba", "abc", "bca", "cab"}));
        System.out.println("结果：通过 " + passed + " / " + (passed + failed) + "（TODO 不计入）");
    }
}
