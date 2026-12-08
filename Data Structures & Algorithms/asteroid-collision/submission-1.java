class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();
        for(int i=0; i<asteroids.length; i++) {
           while(!st.isEmpty() && asteroids[i] < 0 && st.peek() > 0) {
            int sum = asteroids[i] + st.peek();
            if(sum < 0) {
                st.pop();
            } else if (sum == 0) {
                st.pop();
                asteroids[i] = 0;
                break;
            } else {
                asteroids[i] = 0;
                break;
            }
           }
           if(asteroids[i]!=0) {
            st.add(asteroids[i]);
           }
            
        }
         int[] result = new int[st.size()];

        for(int i = 0; i < st.size(); i++) {
            result[i] = st.get(i);
        }

        return result;
    }
}