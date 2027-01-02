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


//re-implementation test syccess - 1/2/27
//watch this diagram - https://drive.google.com/file/d/1zmCbynhSnuOTewHAGbrX50kIhos0wdwv/view?usp=sharing
class Solution {
    public ListNode reverseList(ListNode head) {

        ListNode currNode = head;
        ListNode prevNode = null;

        while(currNode!=null){
            ListNode tempNextNodeForNextIteration = currNode.next;

            currNode.next = prevNode;

            prevNode = currNode;

            currNode = tempNextNodeForNextIteration;

            //t = c.n
            //c.n = p
            //p = c
            //c = t

        }
        

        return prevNode;
    }
}
