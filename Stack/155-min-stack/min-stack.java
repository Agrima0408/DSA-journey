class MinStack {
    private Deque<Integer> st;
    private Deque<Integer> minst;

    public MinStack() {
        st = new ArrayDeque<>();
        minst = new ArrayDeque<>();
    }
    
    public void push(int value) {
        st.push(value);
        if(minst.isEmpty()){
            minst.push(value);
        }
        else{
            minst.push(Math.min(minst.peek(),value));
        }
    }
    
    public void pop() {
        minst.pop();
        st.pop();
    }
    
    public int top() {
        int top = st.peek();
        return top;
    }
    
    public int getMin() {
        int min = minst.peek();
        return min;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */