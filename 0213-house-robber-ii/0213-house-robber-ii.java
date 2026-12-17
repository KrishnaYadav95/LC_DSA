class Solution {
    public int rob(int[] nums) {
        if(nums.length==1) return nums[0];
        // we can start at index 0 and stop at index nums.length-2 
        // or we can start from index 1 to nums.length-1;
        int[] dp1 = new int[nums.length+1];
        Arrays.fill(dp1 , -1);
            int[] dp2 = new int[nums.length+1];
        Arrays.fill(dp2 , -1);
        int n= nums.length;
      return Math.max( f(nums , 0 , n-1 , dp1) , f(nums , 1 , n , dp2) );
    }
    int f(int[] nums , int idx , int n , int[] dp){
        if(idx>n-1){
            return 0;
        }
        if(dp[idx]!=-1) return dp[idx];
    int take=  nums[idx]+  f(nums , idx+2 , n , dp);
    int skip=  f(nums , idx+1 , n, dp);
    return dp[idx]= Math.max(take , skip);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna