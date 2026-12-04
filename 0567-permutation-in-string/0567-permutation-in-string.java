class Solution {
    public boolean checkInclusion(String s1, String s2) {
       
        int k= s1.length();
        int i=0;
        int j=0;

        while(j<s2.length()){
            if(j-i+1>k){
                i++;
            }
            if(j-i+1==k){
                if(isSame(s1 , s2.substring(i,j+1))) return true;
            }
            
            j++;
        }
        return false;
    }
    boolean isSame(String s1 , String s2){
       HashMap<Character , Integer> map1 = new HashMap<>();
       HashMap<Character, Integer > map2= new HashMap<>();
       for(int i=0;i<s1.length();i++){
        map1.put(s1.charAt(i) , map1.getOrDefault(s1.charAt(i) , 0)+1);
       }
       for(int i=0;i<s2.length();i++){
        map2.put(s2.charAt(i) , map2.getOrDefault(s2.charAt(i) , 0)+1);
       }
       return map1.equals(map2);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna