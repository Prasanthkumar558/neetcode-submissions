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
    public ListNode sortList(ListNode head) {
        
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a,b) -> a.val - b.val);

        ListNode temp = head;
        ListNode ans = new ListNode(-1);
        ListNode temp2 = ans;

        while(temp != null){
            pq.add(temp);
            temp = temp.next;
        }

        temp = head;

        while(!pq.isEmpty()){
            temp2.next = pq.poll();
            temp2 = temp2.next;
        }

        temp2.next = null;
        return ans.next;
    }
}
