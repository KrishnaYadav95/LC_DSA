class Solution {
    public int subarraysDivByK(int[] nums, int k) {
      int i=0;
      int j=0;
      int sum=0;
      HashMap<Integer, Integer> map = new HashMap<>();
      int count=0;
      map.put(0, 1);
      while(j<nums.length){
        sum+=nums[j];
        int rem= ((sum%k)+k)%k;
       
         count+=map.getOrDefault(rem, 0);
         map.put(rem, map.getOrDefault(rem, 0)+1);
        j++;
      }
      return count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna