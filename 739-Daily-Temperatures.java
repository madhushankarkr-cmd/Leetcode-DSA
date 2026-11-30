class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        // Approach 1 Brute force
        /*
        int[] days = new int[temperatures.length];

        for(int i = 0; i < temperatures.length; i++){
            for(int j = i+1;j<temperatures.length;j++){
                if (temperatures[j] > temperatures[i]) {
                    days[i] = j - i;
                    break;
                }
            }
        }
        return days;
        */
        //Approach 2
        int[] days = new int[temperatures.length];
        Stack<Integer> st = new Stack<>();
        st.push(0);

        for(int i = 0; i < temperatures.length; i++){
            int curr = temperatures[i];
            while(!st.isEmpty()){
                int ind = st.peek();
                int temp = temperatures[ind];
                if(temp<curr){
                    days[ind] = i - ind;
                    st.pop();
                } else {
                    break;
                }
            }
            st.push(i);
        }
        return days;
    }
}