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
    public ListNode removeNthFromEnd(ListNode head, int n) {

       // if(head==null || head.next==null)return null;

        //  left=head;
        ListNode right=head;
        // ListNode temp=
        ListNode dummy=new ListNode(0,head);
        ListNode left=dummy;

          for(int i=0;i<n;i++){
            right=right.next;
        }

        // if(right==null){left}

        while(right!=null){
            left=left.next;
            right=right.next;
        }

        left.next=left.next.next;

        return dummy.next;
    }
}
