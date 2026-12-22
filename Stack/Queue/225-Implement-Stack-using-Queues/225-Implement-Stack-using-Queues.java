class MyStack {
private Queue<Integer> q1;
private Queue<Integer> q2;

    public MyStack() {
        q1 = new ArrayDeque<>();
        q2 = new ArrayDeque<>();
    }
    
    public void push(int x) {
        if(q1.isEmpty()){
        q1.offer(x);
    }
    else{
        q2.offer(x);
        while (!q1.isEmpty()) {
         q2.offer(q1.poll());
        }

        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;
    }
    }
    
    public int pop() {
        int top = q1.poll();
        return top;
    }
    
    public int top() {
        int top = q1.peek();
        return top;
    }
    
    public boolean empty() {
        return (q1.isEmpty()&&q2.isEmpty());
        
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */
