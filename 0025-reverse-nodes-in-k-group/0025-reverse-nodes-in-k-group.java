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
    public ListNode reverseKGroup(ListNode head, int k) {
        int count=0;
        ListNode temp1=head;
        ListNode temp2=head;
        ListNode newhead=head;
        ListNode prevTail= null;
        while(temp2!=null ){
            count++;
           
            if(count==k){                                                                                          ListNode temp3=temp2.next;
                ListNode temp4= reverse(temp1 , temp2);
                if(prevTail == null) newhead = temp4;
               else   prevTail.next=temp4;
                 temp1.next=temp3;
               
                prevTail=temp1;
                temp1=temp3;
                temp2=temp3; 
              
              
               
                count=0;
            }else
            temp2=temp2.next;
        }
        return newhead;
    }
    ListNode reverse(ListNode head , ListNode tail){
        ListNode stop= tail.next;
        // why tail.next becoz we also have to reverse the tail node so we have to include that too
        ListNode curr= head;
        ListNode next= null;
        ListNode prev= null;
        while(curr!=stop){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        return prev;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna