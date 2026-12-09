class Solution {
    public int longestSubarray(int[] nums) {
        int[] arr= new int[nums.length];
        Arrays.fill(arr , 1);
        if(Arrays.equals(arr , nums)) return nums.length-1;
        int i=0;
        int j=0;
        int k=0;
        int count=0;
        int max=0;
        while(j<nums.length){
            if(nums[j]==1) count++;
            if(nums[j]==0){
                k++;
                while(k>1){
                    if(nums[i]==1) count--;
                    else k--;
                    i++;
                }
            }
             max=Math.max(max , count);
            j++;
        }
        return max;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna