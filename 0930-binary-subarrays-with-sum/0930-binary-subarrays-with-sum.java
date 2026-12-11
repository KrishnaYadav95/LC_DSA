class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int count=0;
       
        for(int i=0;i<nums.length;i++){
             int sum=0;
            for(int j=i;j<nums.length;j++){
                sum+=  nums[j];
                if(sum==goal) count++;
            }
        }
        return count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna