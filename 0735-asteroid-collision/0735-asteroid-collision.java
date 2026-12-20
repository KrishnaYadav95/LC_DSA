class Solution {
    public int[] asteroidCollision(int[] nums) {
        Stack<Integer> st= new Stack<>();
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                st.push(nums[i]);
            }else{
                while( !st.isEmpty()&& st.peek()>0 &&  st.peek()<-nums[i]){
                    st.pop();
                }
                if(!st.isEmpty()  && st.peek()>-nums[i]){
                    continue;
                }
                
                if(st.isEmpty() || st.peek()<0){
                    st.push(nums[i]);
                }
                if(!st.isEmpty() && -nums[i]==st.peek()){
                    st.pop();
                }
            }
        }
        int[] arr= new int[st.size()];
        for(int i=arr.length-1;i>=0;i--){
            arr[i]=st.pop();
        }
        return arr;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna