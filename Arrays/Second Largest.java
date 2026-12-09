/*Given an array of integers nums, return the second-largest element in the array. If the second-largest element does not exist, return -1.

Example 1:
Input: nums = [8, 8, 7, 6, 5]

Output: 7

Explanation:

The largest value in nums is 8, the second largest is 7

Example 2:
Input: nums = [10, 10, 10, 10, 10]

Output: -1

Explanation:

The only value in nums is 10, so there is no second largest value, thus -1 is returned
Constraints:
1 <= nums.length <= 105
-104 <= nums[i] <= 104
nums may contain duplicate elements.
*/

class Solution {
    public int secondLargest(int[] nums) {
        if(nums == null || nums.length < 2) {
            return -1;
        }
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int num : nums) {
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num < largest) {
                secondLargest = num;
            }
        }
        return secondLargest == Integer.MIN_VALUE ? -1 : secondLargest;
    }
}

/* 
APPROACH:-
-> Intialize the largest and secondLargest with Integer.MIN_VALUE
-> Traverse the entire array and update the largest and secondLargest accordingly
-> Finally, return the secondLargest if it is not Integer.MIN_VALUE, else return -1
Time Complexity: O(n) where n is the length of the array
Space Complexity: O(1) as we are using constant space
*/  