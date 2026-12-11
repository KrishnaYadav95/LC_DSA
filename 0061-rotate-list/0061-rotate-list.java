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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null) return head;
        
        ListNode temp= head;
        int count=0;
        while(temp!=null){
            count++;
            temp=temp.next;
        }
        // count==length of ll
        k=k%count;
        if(k==0) return head;
        temp=head;
        int count2=count-k-1;
        while(count2>0){
            count2--;
            temp=temp.next;
        }
        ListNode temp2=temp.next;
        // temp2= 4->5
        ListNode temp3= temp2;
        ListNode prev= null;
        while(temp3!=null){
            prev=temp3;
            temp3=temp3.next;
        }
        prev.next=head;
        temp.next=null;
        return  temp2;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna