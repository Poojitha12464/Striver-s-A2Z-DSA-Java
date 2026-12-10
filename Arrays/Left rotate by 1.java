/*
Given an integer array nums, rotate the array to the left by one.

Note: There is no need to return anything, just modify the given array.

Example 1:
Input: nums = [1, 2, 3, 4, 5]

Output: [2, 3, 4, 5, 1]

Explanation:

Initially, nums = [1, 2, 3, 4, 5]

Rotating once to left -> nums = [2, 3, 4, 5, 1]

Example 2:
Input: nums = [-1, 0, 3, 6]

Output: [0, 3, 6, -1]

Explanation:

Initially, nums = [-1, 0, 3, 6]

Rotating once to left -> nums = [0, 3, 6, -1]
Constraints:
1 <= nums.length <= 105
-104 <= nums[i] <= 104
*/

class Solution{
    public void leftRotate(int nums[]){
        int n=nums.length;
        int temp=nums[0];
        for(int i=0;i<n-1;i++){
            nums[i]=nums[i+1];
        }
        nums[n-1]=temp;
    }
}

/* Approach:
1. Store the first element of the array in a temporary variable temp.
2. Iterate through the array from index 0 to n-2, and for each index i, assign the value of nums[i+1] to nums[i].
3. After the loop, assign the value of temp to the last index of the array nums[n-1].
Time Complexity: O(n), where n is the length of the input array nums. We traverse the array once.
Space Complexity: O(1), as we are using a constant amount of extra space for the temporary variable temp.
*/  

//using bitwise XOR operator
class Solution{
    public void leftRotate(int nums[]){
        int n=nums.length;
        for(int i=0;i<n-1;i++){
            nums[i]=nums[i]^nums[i+1];
            nums[i+1]=nums[i]^nums[i+1];
            nums[i]=nums[i]^nums[i+1];
        }
    }
}

/* Approach:
1. Iterate through the array from index 0 to n-2.
2. For each index i, perform the following operations using the bitwise XOR operator:
   a. nums[i] = nums[i] ^ nums[i+1]
   b. nums[i+1] = nums[i] ^ nums[i+1]
   c. nums[i] = nums[i] ^ nums[i+1]
3. This effectively swaps the elements at index i and i+1 without using a temporary variable.
Time Complexity: O(n), where n is the length of the input array nums. We traverse the array once.
Space Complexity: O(1), as we are using a constant amount of extra space for the operations.
*/  
