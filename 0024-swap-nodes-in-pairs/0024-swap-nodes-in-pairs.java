// #intuition: Walk the list two nodes at a time and rewire their next pointers to swap each adjacent pair without touching node values.
// #approach: Use a dummy head and a prev pointer; repeatedly swap (first, second) by relinking prev -> second -> first -> nextPair, then advance prev to first.
// #complexity: Time: O(n) | Space: O(1)
class Solution {
    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;

        while (prev.next != null && prev.next.next != null) {
            ListNode first = prev.next;
            ListNode second = first.next;

            first.next = second.next;
            second.next = first;
            prev.next = second;

            prev = first;
        }

        return dummy.next;
    }
}