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
    public ListNode deleteMiddle(ListNode head) {
          if (head == null || head.next == null) {
            return null;
        }
        ListNode temp= head;
        int count=0;
        while(temp!=null){
        count++;
        temp=temp.next;
        }
        temp= head;
        int count2=0;
        while(temp!=null){
            if(count2==(count/2)-1){
                temp.next=temp.next.next;
               break;
            }else{
            temp=temp.next;
            count2++;
            }
        }
        return head;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna