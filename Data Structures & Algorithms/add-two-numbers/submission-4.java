/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode temp=new ListNode(0);
        ListNode ans=temp;
        // int sum=0;
        int carry=0;

        while(l1!=null || l2!=null ||carry!=0){
            int v1=(l1!=null)?l1.val:0;
            int v2=(l2!=null)?l2.val:0;

            int sum=v1+v2+carry;
            temp.next=new ListNode(sum%10);
            carry=sum/10;

            l1=(l1!=null)?l1.next:null;
            l2=(l2!=null)?l2.next:null;
            temp=temp.next;

            
            
            }

        return ans.next;

    }
}
