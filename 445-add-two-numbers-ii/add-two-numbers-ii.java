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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode();
        ListNode curr = dummy;

        Stack<Integer> stack1 = new Stack();
        ListNode temp = l1;
        while(temp!=null){
            stack1.push(temp.val);
            temp = temp.next;
        }

        Stack<Integer> stack2 = new Stack();
        ListNode temp1 = l2;
        while(temp1 != null){
            stack2.push(temp1.val);
            temp1 = temp1.next;
        }

        int carry = 0;
        ListNode head = null;
        while(!stack1.isEmpty() || !stack2.isEmpty() || carry != 0){
            int sum = carry;
            if(!stack1.isEmpty()){
                sum += stack1.pop();
            }if(!stack2.isEmpty()){
                sum += stack2.pop();
            }

            carry = sum / 10;
            ListNode node = new ListNode(sum % 10);
            node.next = head;
            head = node;
        }
        return head;
    }
}