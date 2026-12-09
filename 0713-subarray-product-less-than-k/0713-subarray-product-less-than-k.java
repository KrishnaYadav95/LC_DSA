class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if(k<=1) return 0;
        int i=0;
        int j=0;
        long prod=1;
        int count=0;
        while(j<nums.length){
            prod*=nums[j];
            while(prod>=k){
                prod= prod/nums[i];
                i++;
            }
           
                count+=(j-i+1);
         
            j++;
        }
        return count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna