package leetcode.d3;

/**
 * 链表节点（Hot 100 链表题通用）
 * 与 LeetCode 160 / 206 / 21 等题给出的 ListNode 定义一致
 */
public class ListNode {
    public int val;
    public ListNode next;

    public ListNode() {
    }

    public ListNode(int val) {
        this.val = val;
    }

    public ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}
