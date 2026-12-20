class MyQueue {
    private Deque<Integer> st1;
    private Deque<Integer> st2;

    public MyQueue() {
        st1 = new ArrayDeque<>();
        st2 = new ArrayDeque<>();
    }
    
    public void push(int x) {
        st1.push(x);
    }
    
    public int pop() {
        moveIfNeeded();
        int top = st2.pop();
        return top;
    }
    
    public int peek() {
        moveIfNeeded();
        int top = st2.peek();
        return top;
    }
    
    public boolean empty() {
        return st1.isEmpty() && st2.isEmpty();
    }

    private void moveIfNeeded() {
    if (st2.isEmpty()) {
        while (!st1.isEmpty()) {
            st2.push(st1.pop());
        }
    }
}
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */
