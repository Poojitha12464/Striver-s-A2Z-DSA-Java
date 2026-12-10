/* Given a binary array nums, return the maximum number of consecutive 1s in the array.

A binary array is an array that contains only 0s and 1s.

Example 1:
Input: nums = [1, 1, 0, 0, 1, 1, 1, 0]

Output: 3

Explanation:

The maximum consecutive 1s are present from index 4 to index 6, amounting to 3 1s

Example 2:
Input: nums = [0, 0, 0, 0, 0, 0, 0, 0]

Output: 0

Explanation:

No 1s are present in nums, thus we return 0

Constraints:
1 <= nums.length <= 105
nums[i] is either 0 or 1.
*/

class Solution{
    public int MaxConsecutiveOnes(int nums[]){
        int count=0;
        int maxcount=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==1){
                count++;
            }
            else{
                maxcount=Math.max(maxcount,count);
                count=0;
            }
        }
        return Math.max(maxcount, count);
    }
}

/* Approach:
1. Initialize two variables, count and maxcount, to keep track of the current count of consecutive 1s and the maximum count found so far.
2. Iterate through the binary array nums.
3. If the current element is 1, increment the count variable.
4. If the current element is 0, update maxcount with the maximum of maxcount and count, and reset count to 0.
5. After the loop, return the maximum of maxcount and count to account for the case where the array ends with 1s.

Time Complexity: O(n), where n is the length of the input array nums. We traverse the array once.
Space Complexity: O(1), as we are using a constant amount of extra space for the
    variables count and maxcount. 
*/
