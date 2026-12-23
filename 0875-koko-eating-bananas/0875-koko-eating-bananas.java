class Solution {
    public int minEatingSpeed(int[] nums, int h) {
        // it is binary search on answer problem 
        // finding max
        // max should be maximum value of nums because at that speed koko can eat 
        int high=0;
        for(int i:nums) high=Math.max(high , i);
        int low=1;
        int  min=high;
        while(low<=high){
            int mid= low+(high-low)/2;
            if(canEat(nums , mid , h)){
                min=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return min;
    }
    boolean canEat(int[] nums , int mid ,int h){
        int count=0;
        for(int i=0;i<nums.length;i++){
          
               count+=(int)Math.ceil((double)nums[i]/mid);
                
                if(count>h) return false;
            }
        
        return count<=h;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna