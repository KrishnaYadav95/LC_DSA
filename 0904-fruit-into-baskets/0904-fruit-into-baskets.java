class Solution {
    public int totalFruit(int[] nums) {
        HashSet<Integer> set= new HashSet<>();
        HashMap<Integer , Integer> map = new HashMap<>();
        int i=0;
        int j=0;
        int max=0;
        while(j<nums.length){
           map.put(nums[j] , map.getOrDefault(nums[j],0)+1);
            
            if(map.size()>2){
                
                while(map.size()>2){
                    if(map.get(nums[i])==1) map.remove(nums[i]);
                    else{
                       map.put(nums[i] ,  map.getOrDefault(nums[i] , 0)-1);
                    }
                    i++;
                }
                
            }
             
             max=Math.max(max, j-i+1);
            j++;
        }
        return max;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna