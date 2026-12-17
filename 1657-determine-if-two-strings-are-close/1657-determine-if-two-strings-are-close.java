class Solution {
    public boolean closeStrings(String word1, String word2) {
        if(word1.length()!=word2.length()) return false;
        HashMap<Character , Integer> map1= new HashMap<>();
        HashMap<Character , Integer> map2= new HashMap<>();
        for(int i=0;i<word1.length();i++){
            map1.put(word1.charAt(i) , map1.getOrDefault(word1.charAt(i) , 0)+1);
        }
         for(int i=0;i<word2.length();i++){
            map2.put(word2.charAt(i) , map2.getOrDefault(word2.charAt(i) , 0)+1);
        }
        if (!map1.keySet().equals(map2.keySet())) return false;
        // now store values in treemap .. so that we will get them in sorted order 
        TreeMap<Integer, Integer> tm1= new TreeMap<>();
        TreeMap<Integer, Integer> tm2= new TreeMap<>();
        for(int freq: map1.values()){
            tm1.put(freq , tm1.getOrDefault(freq,0)+1);
        }
        for(int freq: map2.values()){
            tm2.put(freq , tm2.getOrDefault(freq , 0)+1);
        }
        return tm1.equals(tm2);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna