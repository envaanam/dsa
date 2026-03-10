package com.ev;

/**
 * 2 Linked lists stores a non-neg number with each digit in each node in a reverse order
 * Add those 2 and get the result in same format in a new linked list
 */

public class Add2NumsLinkedList {

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        ListNode head = new ListNode();
        ListNode currentNode = head;
        ListNode previousNode = head;
        ListNode first = l1;
        ListNode second = l2;
        int carry = 0;
        while(first != null && second != null) {
            int r = first.val + second.val + carry;
            int reminder = r % 10;

            carry = r != 0 ? r / 10 : 0;
            currentNode.next = new ListNode(0);
            currentNode.val = reminder;
            previousNode = currentNode;
            currentNode = currentNode.next;
            first = first.next;
            second = second.next;
        }
        if(first == null) {
            while(second != null) {
                int val = second.val;
                int r = val + carry;
                int reminder = r % 10;
                carry = r != 0 ? r / 10 : 0;
                currentNode.next = new ListNode(0);
                currentNode.val = reminder;
                previousNode = currentNode;
                currentNode = currentNode.next;
                second = second.next;
            }
        } else {
            while(first != null) {
                int val = first.val;
                int r = val + carry;
                int reminder = r % 10;
                carry = r != 0 ? r / 10 : 0;
                currentNode.next = new ListNode(0);
                currentNode.val = reminder;
                previousNode = currentNode;
                currentNode = currentNode.next;

                first = first.next;
            }
        }
        if(carry == 1) {
            currentNode.val = carry;
        } else {
            previousNode.next = null;
        }
        return head;

    }

    static class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }
}
