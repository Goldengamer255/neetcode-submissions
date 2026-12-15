class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        int curr = (right + left)/2;

        while (left <= right) {
            if (nums[curr] == target) {
                return curr;
            } else if (target < nums[curr]) {
                right = curr - 1;
                curr = (left + right)/2; 
            } else {
                left = curr + 1;
                curr = (left + right)/2;
            }
        }
        return -1;
    }
}
