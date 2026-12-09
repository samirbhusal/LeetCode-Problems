class Solution {
    public int searchInsert(int[] nums, int target) {
        int i = 0;
        while(i < nums.length){
            if(nums[i] == target || nums[i] > target){
                return i;
            }
            i++;
        }
        return i;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna