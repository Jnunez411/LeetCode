



class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2){
        // 123 +456 
        // node one 3->2>1
        // node two 6->5->4
        ListNode temp= new ListNode();
        ListNode curr = temp;
        int carry=0;
        while (l1 != null || l2 !=null || carry !=0) {
            int v1 = l1!=null ? l1.val : 0;
            int v2 = l2 != null ? l2.val : 0 ;
            // add 
            int tempsum = v1 +v2 + carry ;
            carry =tempsum/10;
            tempsum = tempsum % 10;
            curr.next = new ListNode(tempsum);
            //move ptrs
            curr = curr.next;
            l1=l1.next != null ? l1.next : null ;
            l2 = l2.next != null ? l2.next : null ;
        }
        return temp.next  ;
    }
}
