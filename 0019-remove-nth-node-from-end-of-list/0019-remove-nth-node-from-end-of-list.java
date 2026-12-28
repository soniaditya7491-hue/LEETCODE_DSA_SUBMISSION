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
    public ListNode removeNthFromEnd(ListNode head, int n) 
    {
        ListNode prev= null;
        ListNode next= null;
        ListNode curr=head;
        while(curr!=null)
        {
            next=curr.next;
            curr.next=prev;

            prev=curr;
            curr=next;
        }
        head=prev;




      ListNode temp=head;
    if (n == 1)
    {
            head = head.next;
    } 
    else{

   
            for(int i=1;i<n-1 && temp!=null;i++)
            {
                temp=temp.next;
            }
                temp.next=temp.next.next;

    }



         prev= null;
         next= null;
         curr=head;
        while(curr!=null)
        {
            next=curr.next;
            curr.next=prev;

            prev=curr;
            curr=next;
        }
        head=prev;
       return head;
    }
}