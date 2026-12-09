class MyQueue {
 Stack<Integer> helper = new Stack<>();
  Stack<Integer> st  = new Stack<>();
    public MyQueue() {
      
    }
    
    // public void push(int x) {
    //     st.push(x);
    // }
    
    // public int pop() {
       
    //     while(st.size()>1){
    //         helper.push(st.pop());
    //     }
    //     int remove = st.pop();
    //     while(helper.size()>0){
    //         st.push(helper.pop());
    //     }
    //     return remove;
    // }
    
    // public int peek() {
    //     while(st.size()>1){
    //         helper.push(st.pop());
    //     }
    //     int peek = st.peek();
    //     while(helper.size()>0){
    //         st.push(helper.pop());
    //     }
    //     return peek;

    // }
    
    // public boolean empty() {
    //     return (st.size()==0);
    // }
    public void push(int x) {
        while(st.size()>0){
            helper.push(st.pop());

        }
        st.push(x);
        while(helper.size()>0){
            st.push(helper.pop());
        }
    }
    
    public int pop() {
       return st.pop();
    }
    
    public int peek() {
        return st.peek();

    }
    
    public boolean empty() {
        return (st.size()==0);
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