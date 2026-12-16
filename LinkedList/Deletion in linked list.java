/* Given the head of a singly linked list and a value, delete the first node that contains the given value and return the new head of the list.

Example 1:
Input: head = [1, 2, 3, 4, 5], val = 3
Output: [1, 2, 4, 5]

Example 2:
Input: head = [5], val = 5
Output: []

Example 3:
Input: head = [5, 1, 2, 3], val = 5
Output: [1, 2, 3]

Constraints:
- The number of nodes in the list is in the range [0, 100].
- -100 <= Node.val <= 100
- -100 <= val <= 100
*/

class Solution {
    public ListNode deleteNode(ListNode head, int val) {
        // Create a dummy node to handle edge cases
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode current = dummy;

        // Traverse the list to find the node to delete
        while (current.next != null) {
            if (current.next.val == val) {
                // Delete the node by skipping it
                current.next = current.next.next;
                break; // Exit after deleting the first occurrence
            }
            current = current.next;
        }

        return dummy.next; // Return the new head of the list
    }
}

/* Time Complexity: O(n), where n is the number of nodes in the linked list.
   Space Complexity: O(1), as we are using a constant amount of extra space. */