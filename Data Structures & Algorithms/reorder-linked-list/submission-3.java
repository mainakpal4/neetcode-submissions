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
    public void reorderList(ListNode head) {
        if(head==null || head.next==null)return ;
        
        ListNode slow=head;
        ListNode fast=head.next;

        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }

      ListNode lefthead=head;
        ListNode righthead=slow.next;
        slow.next=null;

        ListNode prev=null;
        ListNode curr=righthead;
        ListNode next=curr.next;

        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }

         righthead=prev;
       // ListNode temp=new ListNode(0);

       while(righthead!=null){
        ListNode temp1=lefthead.next;
        ListNode temp2=righthead.next;
        lefthead.next=righthead;
        righthead.next=temp1;
        lefthead=temp1;
        righthead=temp2;

       }
    }
}
