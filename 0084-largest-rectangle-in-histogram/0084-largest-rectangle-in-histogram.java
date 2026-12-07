class Solution {
    public int largestRectangleArea(int[] arr) {
        int n = arr.length;
        int []next = new int[n];
        next[n-1] = n;
        Stack<Integer> st = new Stack<>();
        st.push(n-1);
        for(int i = n-2;i>=0;i--){
            while(st.size()>0 && arr[st.peek()]>=arr[i]) st.pop();
            if(st.size()==0) next[i] = n;
            else{
                next[i] = st.peek();
            }
            st.push(i);
        }
        while(st.size()>0) st.pop();

        int []pre = new int[n];
        pre[0] = -1;
        st.push(0);

        for(int i = 1;i<n;i++){
            while(st.size()>0 && arr[st.peek()]>=arr[i]) st.pop();
            if(st.size()==0) pre[i] = -1;
            else{
                pre [i] = st.peek();
            }
            st.push(i);
        }
        int maxarea = 0;
        for(int i =0; i<n;i++){
            int area = arr[i] * (next[i]-pre[i]-1);
            maxarea = Math.max(maxarea,area);
        }
        return maxarea;
    }
}