class Solution {
    public int findMaxLength(int[] nums) {
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0) nums[i]=-1;
        }
         HashMap<Integer, Integer> map = new HashMap<>();
        int i=0;
        int j=0;
        int count=0;
        int sum=0;
        map.put(0,-1);
        
         while(j<nums.length){
    sum+=nums[j];

    if(map.containsKey(sum)){
        count=Math.max(count,j-map.get(sum));
    }
    else{
        map.put(sum,j);
    }

    j++;
}
return count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna