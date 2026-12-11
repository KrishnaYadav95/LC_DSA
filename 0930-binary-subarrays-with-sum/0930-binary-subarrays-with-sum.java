class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        HashMap<Integer , Integer> map = new HashMap<>();
        int totalcount=0;
        int currsum=0;
        map.put(0,1);
        for(int i=0;i<nums.length;i++){
             currsum+=nums[i];
           
            if(map.containsKey(currsum-goal)){
                totalcount+=(map.get(currsum-goal));
            }
            map.put(currsum , map.getOrDefault(currsum , 0)+1);
        }
        return totalcount;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna