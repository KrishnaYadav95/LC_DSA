class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character , Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i) , map.getOrDefault(s.charAt(i) ,0)+1);
        }
        if(map.size()==k) return 0;
       
        List<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list);

        int size = map.size()-k;
        int count = 0;

        for(int i=0;i<size;i++){
            count += list.get(i);
        }
        return count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna