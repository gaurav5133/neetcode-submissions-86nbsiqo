class Solution {
    public int calPoints(String[] operations) {
        int totalscore = 0; 
        Stack<Integer> st = new Stack<>();
        for(int i=0; i<operations.length; i++) {
            if(operations[i].equals("+")) {
                int val1 = st.pop();
               int val2 = st.pop();
               int total = val1 + val2;
               st.push(val2);
               st.push(val1);
               st.push(total);
            } else if(operations[i].equals("D")) {
                st.push(2 * st.peek());
            } else if (operations[i].equals("C")) {
                st.pop();
            } else {
               st.push(Integer.parseInt(operations[i]));
            }
        }
        while(st.size() > 0) {
            totalscore += st.pop();
        }
        return totalscore;
    }
}