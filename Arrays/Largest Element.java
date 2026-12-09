/*Given an array of integers nums, return the value of the largest element in the array

Example 1:
Input: nums = [3, 3, 6, 1]

Output: 6

Explanation: The largest element in array is 6

Example 2:
Input: nums = [3, 3, 0, 99, -40]

Output: 99

Explanation: The largest element in array is 99
Constraints:
1 <= nums.length <= 105
-104 <= nums[i] <= 104
nums may contain duplicate elements.
*/

class Solution {
    public int largestElement(int[] nums) {
        if(nums == null || nums.length == 0) {
            throw new IllegalArgumentException("Array is empty or null");
        }
        int max = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > max) {
                max = nums[i];
            }
        }
        return max;
    }
}

/* 
APPROACH:-
-> Intialize the ans with starting element
-> Traverse the entire array and update the ans if the element is greater then ans
-> Finally, return the ans

Time Complexity: O(n) where n is the length of the array
Space Complexity: O(1) as we are using constant space
*/

