// #intuition: Check if k nodes remain; if so, reverse them in-place and connect back to the list, leaving any tail < k untouched.
// #approach: Dummy head + iterative group reversal; locate the kth node, reverse [groupStart..kth] in-place, relink prevGroupEnd and move on.
// #complexity: Time: O(n) | Space: O(1)
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k <= 1) {
            return head;
        }

        ListNode dummy = new ListNode(0, head);
        ListNode prevGroupEnd = dummy;

        while (true) {
            ListNode kth = getKth(prevGroupEnd, k);
            if (kth == null) {
                break;
            }

            ListNode nextGroupStart = kth.next;
            ListNode prev = nextGroupStart;
            ListNode curr = prevGroupEnd.next;

            // Reverse the current k-group in-place
            while (curr != nextGroupStart) {
                ListNode temp = curr.next;
                curr.next = prev;
                prev = curr;
                curr = temp;
            }

            ListNode oldGroupStart = prevGroupEnd.next;
            prevGroupEnd.next = kth;
            prevGroupEnd = oldGroupStart;
        }

        return dummy.next;
    }

    private ListNode getKth(ListNode curr, int k) {
        while (curr != null && k > 0) {
            curr = curr.next;
            k--;
        }
        return curr;
    }
}