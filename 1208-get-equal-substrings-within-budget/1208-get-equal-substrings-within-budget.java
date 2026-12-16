class Solution {
    public int equalSubstring(String s, String t, int maxcost) {
        // s and t are sorted
        // so minimum cost can be attained using changing initial values
        int i=0;
        int j=0;
        int cost=0;
        int max=0;

        char[] s1= s.toCharArray();
        char[] t1= t.toCharArray();

        while(j<s.length()){
            cost += Math.abs(s1[j] - t1[j]);
            while(cost>maxcost){
                cost -= Math.abs(s1[i] - t1[i]);
                i++;
            }
            
                max=Math.max(max , j-i+1);
                   
            j++;    
        }
        return max;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna