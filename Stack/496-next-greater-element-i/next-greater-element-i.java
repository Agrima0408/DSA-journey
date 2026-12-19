class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Deque<Integer> st = new ArrayDeque<>();
        Map<Integer,Integer> map = new HashMap<>();
        int[] ans = new int[nums1.length];
        int nge=0;


        for(int i = nums2.length-1;i>=0;i--){
            while(!st.isEmpty() && st.peek()<=nums2[i]){
                st.pop();
            }
            if(st.isEmpty()){
                nge=-1;
            }
            else{
                nge=st.peek();
            }
            
            map.put(nums2[i],nge);
            st.push(nums2[i]);
        }

        for(int i = 0; i < nums1.length; i++) {
            ans[i] = map.get(nums1[i]);
        }

        return ans;
    }
}