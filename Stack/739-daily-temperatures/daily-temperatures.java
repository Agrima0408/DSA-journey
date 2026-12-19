class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] answer = new int[temperatures.length];
        Deque<Integer> st = new ArrayDeque<>();

        for(int i = temperatures.length-1;i>=0;i--){
            while(!st.isEmpty()&& temperatures[st.peek()]<=temperatures[i]){
                st.pop();
            }
            if(st.isEmpty()) answer[i]=0;
            else{
                answer[i]=st.peek()-i;
            }
            st.push(i);
        }
        return answer;
    }
}