class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
       int n= nums.length;
       int[] leftmax= new int [nums.length];
       int[] rightmax= new int[n];

       // calculate left maximum
       for(int i=0;i<nums.length;i++){
        if(i%k==0){
            leftmax[i]=nums[i];
        }else{
            leftmax[i]= Math.max(nums[i] , leftmax[i-1]);
        }
       }
        // calculate rightmax
        for(int i=n-1;i>=0;i--){
            if(i==n-1||(i+1)%k==0) rightmax[i]=nums[i];
            else rightmax[i]= Math.max(rightmax[i+1] , nums[i]);
        }
        // calcuating each window maximum
        int[] ans= new int [n-k+1];
        for(int i=0;i<ans.length;i++){
            ans[i]= Math.max(leftmax[i+k-1] , rightmax[i]);
        }
       
       return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna