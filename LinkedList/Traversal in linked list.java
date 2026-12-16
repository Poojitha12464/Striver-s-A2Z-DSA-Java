/*Given the head of a singly Linked List. Traverse the entire Linked List and return its elements in an array in the order of their appearance.

Example 1:
Input: linkedList = [5, 4, 3, 1, 0]

Output: [5, 4, 3, 1, 0]

Explanation:

The nodes in the Linked List are 5 -> 4 -> 3 -> 1 -> 0, with the head pointing to node with value 5.

Example 2:
Input: linkedList = [1]

Output: [1]

Explanation:

Only one node (head) present in the list.
Constraints:
0 <= number of nodes in the Linked List <= 105
0 <= ListNode.val <= 104
*/

class Solution {
    public int[] traverseLinkedList(ListNode head) {
        List<Integer> resultList = new ArrayList<>();
        ListNode currentNode = head;

        while (currentNode != null) {
            resultList.add(currentNode.val);
            currentNode = currentNode.next;
        }

        // Convert List<Integer> to int[]
        int[] resultArray = new int[resultList.size()];
        for (int i = 0; i < resultList.size(); i++) {
            resultArray[i] = resultList.get(i);
        }

        return resultArray;
    }
}

/* Time Complexity: O(n), where n is the number of nodes in the linked list.
   Space Complexity: O(n), for storing the elements in the result list. */