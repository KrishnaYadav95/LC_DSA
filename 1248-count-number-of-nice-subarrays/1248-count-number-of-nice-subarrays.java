class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
       return f(nums , k) -f(nums ,k-1);
    }
    int f(int[] nums , int k){
         int i=0;
        int j=0;
        int count=0;
        int ans=0;
        while(j<nums.length){
            if(nums[j]%2!=0) count++;

            while(count>k){
                if(nums[i]%2!=0) count--;
                i++;
            } 
            if(count<=k){
                ans+=j-i+1;
            }
            j++;
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna