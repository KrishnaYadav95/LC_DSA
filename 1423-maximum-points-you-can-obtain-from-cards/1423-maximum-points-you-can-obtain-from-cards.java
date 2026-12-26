class Solution {
    public int maxScore(int[] nums, int k) {
        int n= nums.length;
        int tsum=0;
        int sum=0;
        
            for(int i: nums) tsum+=i;
          if(k==n)  return tsum;

        int i=0;
        int j=0;
        int size=n-k;
        int max=0;
        while(j<nums.length ){
            sum+=nums[j];
            if(j-i+1>size){
                sum-=nums[i];
                i++;
            }
            if(j-i+1==size){
                max=Math.max(max , tsum-sum);
            }
            j++;
        }
        return max;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna