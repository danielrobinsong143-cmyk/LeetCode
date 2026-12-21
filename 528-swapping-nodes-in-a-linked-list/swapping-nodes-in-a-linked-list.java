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
    public ListNode swapNodes(ListNode head, int k) {
        ListNode first = head;
        for(int i=1; i<k; i++){
            first = first.next;
        }
        ListNode fast = first;
        ListNode second = head;
        while(fast.next!=null){
            fast = fast.next;
            second = second.next;
        }
        int temp = first.val;
        first.val = second.val;
        second.val = temp;
        return head;
        // ListNode temp = head;
        // int len = 0;
        // while (temp != null) {
        //     len++;
        //     temp = temp.next;
        // }
        // int[] arr = new int[len];
        // temp = head;
        // int i = 0;
        // while (temp != null) {
        //     arr[i] = temp.val;
        //     i++;
        //     temp = temp.next;
        // }
        // int t = arr[k-1];
        // arr[k-1] = arr[len-k];
        // arr[len-k] = t;

        // ListNode dumm = new ListNode(0);
        // ListNode curr = dumm;
        // i=0;
        // while(i<len){
        //     curr.next = new ListNode(arr[i]);
        //     i++;
        //     curr = curr.next;
        // }
        // return dumm.next;
    }
}