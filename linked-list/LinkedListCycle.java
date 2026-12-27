// https://leetcode.com/problems/linked-list-cycle/
// O(n) time and O(1) auxiliary space.
public class LinkedListCycle {
    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (slow != null && slow.next != null && fast != null &&
               fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }
}
