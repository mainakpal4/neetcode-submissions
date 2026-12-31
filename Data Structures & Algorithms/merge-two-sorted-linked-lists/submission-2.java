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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        // if(list1==null){
        //     return list2;
        // }
        // if(list2==null){
        //     return list1;
        // }
        ListNode temp=new ListNode(0);
        ListNode ans=temp;

        // if(list1.val > list2.val ){
        //     temp=list1;
        // }
        // else{
        //     temp=list2;
        // }

        ListNode temp1=list1;
        ListNode temp2=list2;        

        while(temp1!=null && temp2!=null){
           //temp.next=temp1.val<temp2.val?temp1:temp2;
           if(temp1.val>temp2.val){
            temp.next=temp2;
            temp2=temp2.next;
           }
           else {
            temp.next=temp1;
            temp1=temp1.next;
           }
           
           temp=temp.next;
        }

       if(temp1!=null){
            temp.next=temp1;
        }

        if(temp2!=null){
            temp.next=temp2;
        }

        return ans.next;

    }
}