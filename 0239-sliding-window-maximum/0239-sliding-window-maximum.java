class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int [] leftmax= new int[nums.length];
        int [] rightmax= new int[nums.length];
        // find left max
        for(int i=0;i<nums.length;i++){
            if(i%k==0){// new block starts
            leftmax[i]= nums[i];
            }else{
                leftmax[i]= Math.max(leftmax[i-1] , nums[i]);
            }
        }
        // find rightmax , starting from right side 
        for(int i=nums.length-1;i>=0;i--){
            if(i==nums.length-1|| (i+1)%k==0){
                rightmax[i]= nums[i];
            }
            else{
                rightmax[i]= Math.max(rightmax[i+1] , nums[i]);
            }
        }
        // create new array ans of length n-k+1 to store the every wnidow maximum element from the leftmax and rightmax arary 
        int[] ans= new int[nums.length-k+1];
        for(int i=0;i<ans.length;i++){
            ans[i]= Math.max(leftmax[i+k-1] , rightmax[i]);
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna