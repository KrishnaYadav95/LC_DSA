class Solution {
    public int maxScore(int[] nums, int k) {
        int leftsum=0;
        for(int i=0;i<k;i++){
            leftsum+=nums[i];
        }
        int maxsum=leftsum;
        int rightsum=0;
        int rightindex=nums.length-1;
        for(int i=k-1;i>=0;i--){
            leftsum= leftsum-nums[i];
            rightsum+= nums[rightindex];
            maxsum=Math.max(maxsum , leftsum+rightsum);
            rightindex--;
        }
        return maxsum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna