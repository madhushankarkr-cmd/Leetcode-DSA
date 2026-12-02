class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> st = new ArrayDeque<>();
        for(int i =0;i<operations.length;i++){
            if(operations[i].equals("C")){
                st.pop();
            } else if(operations[i].equals("D")){
                st.push(st.peek()*2);
            } else if(operations[i].equals("+")){
                int l1 = st.pop();
                int l2 = st.peek();
                st.push(l1);
                st.push(l1+l2);
            } else {
                st.push(Integer.parseInt(operations[i]));
            }
        }
    int sum = 0;
    while(!st.isEmpty()){
        sum+=st.pop();
    }
    return sum;
    }
}