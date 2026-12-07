class Solution {
    public int maxVowels(String s, int k) {
        int i=0;
        int j=0;
        int max=0;
        int count=0;
        while(j<s.length()){
        if(isVowel(s.charAt(j))) count++;
        if(j-i+1>k){
            if(isVowel(s.charAt(i))) count--;
            i++;
        }
        if(j-i+1==k){
            max=Math.max(max , count);
          
        }
        j++;
        }
        return max;
    }
    boolean isVowel(char ch){
        if(ch=='a' || ch=='e'|| ch=='i' || ch=='o' || ch=='u') return true;
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna