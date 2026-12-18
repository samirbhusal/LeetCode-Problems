class Solution {
    public ArrayList<Integer> twoSum(int[] arr, int target) {
        // code here
        
        int left = 0;
        int right = arr.length - 1;
        
        while(left < right){
            int sum = arr[left] + arr[right];
            
            if(sum == target){
                return new ArrayList<>(List.of(left+1, right+1));
            }
             else if(sum < target){
                left++;
            } else if(sum > target){
                right--;
            }
            
        }
        return new ArrayList<>(List.of(-1,-1));
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna