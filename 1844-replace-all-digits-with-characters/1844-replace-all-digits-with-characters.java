class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            sb.append(s.charAt(i));
            if(!isChar(s.charAt(i))){
               int x= s.charAt(i)-'0' + s.charAt(i-1)-'0'; 
               char c= (char)(x+'0') ;
              sb.setCharAt(i, c); 
            }
        }
        return sb.toString();
    }
    boolean isChar(char ch){
        return ch>='a' && ch<='z';
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna