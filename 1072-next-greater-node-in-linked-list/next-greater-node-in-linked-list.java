class Solution {
    public int[] nextLargerNodes(ListNode head) {
        ArrayList<Integer> ans = new ArrayList<>();
        Stack<Integer> ok = new Stack<>();
        ListNode temp = head;
        while(temp != null){
            ans.add(temp.val);
            temp = temp.next;
        }
        // for(int i = ans.size()-1;i>=0;i--){
        //     ok.push(ans.get(i));
        // }
        int[] result = new int[ans.size()];
        for(int i = ans.size()-1;i>=0;i--){
           while(ok.size()>0 && ans.get(i)>=ok.peek()) ok.pop();
            if(ok.size()==0) result[i] = 0;
            else result[i] = ok.peek();
            ok.push(ans.get(i));
        }
        return result;
    }
}