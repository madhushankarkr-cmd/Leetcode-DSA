class Solution {
    public String removeStars(String s) {
        Deque<Character> st = new ArrayDeque<>();

        for(int i =0;i<s.length();i++){
            if(s.charAt(i)=='*'){
                st.pop();
            } else{
                st.push(s.charAt(i));
            }
        }
        String result = "";
        while(!st.isEmpty()){
            result = st.pop() + result;
        }

        return result;
    }
}