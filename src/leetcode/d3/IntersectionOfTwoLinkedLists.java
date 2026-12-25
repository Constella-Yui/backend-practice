package leetcode.d3;

/**
 * 160. 相交链表（Easy）—— Day 3 计划加餐
 * https://leetcode.cn/problems/intersection-of-two-linked-lists/
 *
 * 核心思路：双指针 p、q 从头出发，走到 null 就跳到对方表头继续走；走完 m + n 步后两指针必然同时到达交点（无交点时同时为 null）
 * 易错点：比较的是节点引用（p == q），不是 val；无交点时返回 null
 * 复杂度目标：时间 O(m + n)，空间 O(1)
 */
public class IntersectionOfTwoLinkedLists {

    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode pA = headA, pB = headB;
        while(pA != pB){
            pA = pA == null ? headB : pA.next;
            pB = pB == null ? headA : pB.next;
        }
        return pA;
    }

    private static int passed = 0;
    private static int failed = 0;

    private static void test(String name, ListNode expected,
                             java.util.function.Supplier<ListNode> call) {
        try {
            ListNode actual = call.get();
            if (actual == expected) {
                passed++;
                System.out.println("PASS  " + name + " -> " + (actual == null ? "null" : "节点 " + actual.val));
            } else {
                failed++;
                System.out.println("FAIL  " + name + " -> 实际 "
                        + (actual == null ? "null" : "节点 " + actual.val)
                        + "，期望 " + (expected == null ? "null" : "节点 " + expected.val));
            }
        } catch (UnsupportedOperationException e) {
            System.out.println("TODO  " + name + "（" + e.getMessage() + "）");
        } catch (Exception e) {
            failed++;
            System.out.println("ERROR " + name + " : " + e);
        }
    }

    private static ListNode build(int[] vals) {
        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;
        for (int v : vals) {
            cur.next = new ListNode(v);
            cur = cur.next;
        }
        return dummy.next;
    }

    /** 把 tail 接到 head 的尾部，返回 head */
    private static ListNode attach(ListNode head, ListNode tail) {
        if (head == null) {
            return tail;
        }
        ListNode cur = head;
        while (cur.next != null) {
            cur = cur.next;
        }
        cur.next = tail;
        return head;
    }

    public static void main(String[] args) {
        IntersectionOfTwoLinkedLists s = new IntersectionOfTwoLinkedLists();

        // 示例 1：listA = [4,1,8,4,5], listB = [5,6,1,8,4,5]，交点在 8
        ListNode common1 = build(new int[]{8, 4, 5});
        ListNode a1 = attach(build(new int[]{4, 1}), common1);
        ListNode b1 = attach(build(new int[]{5, 6, 1}), common1);
        test("示例 1（交点在 8）", common1, () -> s.getIntersectionNode(a1, b1));

        // 示例 2：listA = [2,6,4], listB = [1,5]，不相交
        ListNode a2 = build(new int[]{2, 6, 4});
        ListNode b2 = build(new int[]{1, 5});
        test("示例 2（不相交）", null, () -> s.getIntersectionNode(a2, b2));

        // 示例 3：listA = [1,9,1,2,4], listB = [3,2,4]，交点在 2
        ListNode common3 = build(new int[]{2, 4});
        ListNode a3 = attach(build(new int[]{1, 9, 1}), common3);
        ListNode b3 = attach(build(new int[]{3}), common3);
        test("示例 3（交点在 2）", common3, () -> s.getIntersectionNode(a3, b3));

        // 同一个链表
        ListNode same = build(new int[]{1, 2, 3});
        test("两个参数是同一个链表", same, () -> s.getIntersectionNode(same, same));

        // 共用一个单节点
        ListNode one = new ListNode(7);
        ListNode a4 = attach(build(new int[]{1, 2, 3, 4}), one);
        ListNode b4 = new ListNode(9);
        b4.next = one;
        test("长链 + 短链，交在尾节点", one, () -> s.getIntersectionNode(a4, b4));

        // 两个 null
        test("两个都是 null", null, () -> s.getIntersectionNode(null, null));

        System.out.println("结果：通过 " + passed + " / " + (passed + failed) + "（TODO 不计入）");
    }
}
