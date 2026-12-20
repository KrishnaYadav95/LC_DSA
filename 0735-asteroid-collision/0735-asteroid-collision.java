class Solution {
    public int[] asteroidCollision(int[] nums) {
        Stack<Integer> st = new Stack<>();
        for(int i=0; i<nums.length; i++){
           boolean destroyed= false;
            while(nums[i]<0 && !st.isEmpty() && st.peek()>0){
                int x=nums[i];
                int y=st.peek();
                if(-x>y){
                    st.pop();
                }
                else if(y>-x){
                    destroyed=true;
                    break;
                }
                else{
                    st.pop();
                    destroyed=true;
                    break;
                }
            }
           if(!destroyed)  st.push(nums[i]);
        }
        int [] arr= new int[st.size()];
        for(int i=arr.length-1;i>=0;i--){
            arr[i]=st.pop();
        }
        return arr;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna