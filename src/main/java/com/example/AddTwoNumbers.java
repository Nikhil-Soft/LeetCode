package com.example;

public class AddTwoNumbers {

    // Linked List Node
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    // Solution class
    static class Solution {

        public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

            // Dummy node to simplify result list creation
            ListNode dummy = new ListNode(0);

            ListNode current = dummy;

            int carry = 0;

            while (l1 != null || l2 != null || carry != 0) {

                // Get value from l1
                int x = (l1 != null) ? l1.val : 0;

                // Get value from l2
                int y = (l2 != null) ? l2.val : 0;

                // Calculate sum
                int sum = x + y + carry;

                // Current digit
                int digit = sum % 10;

                // Carry for next position
                carry = sum / 10;

                // Create new node
                current.next = new ListNode(digit);

                // Move current
                current = current.next;

                // Move l1
                if (l1 != null) {
                    l1 = l1.next;
                }

                // Move l2
                if (l2 != null) {
                    l2 = l2.next;
                }
            }

            // Return actual result
            // dummy itself contains 0 and is not part of result
            return dummy.next;
        }
    }

    // Create linked list from array
    public static ListNode createList(int[] values) {

        ListNode dummy = new ListNode(0);

        ListNode current = dummy;

        for (int value : values) {
            current.next = new ListNode(value);
            current = current.next;
        }

        return dummy.next;
    }

    // Print linked list
    public static void printList(ListNode head) {

        while (head != null) {

            System.out.print(head.val);

            if (head.next != null) {
                System.out.print(" -> ");
            }

            head = head.next;
        }

        System.out.println();
    }

    // Main method
    public static void main(String[] args) {

        // l1 = 2 -> 4 -> 3
        int[] number1 = {2, 4, 3};

        // l2 = 5 -> 6 -> 4
        int[] number2 = {5, 6, 4};

        // Create linked lists
        ListNode l1 = createList(number1);
        ListNode l2 = createList(number2);

        System.out.println("List 1:");
        printList(l1);

        System.out.println("List 2:");
        printList(l2);

        // Create Solution object
        Solution solution = new Solution();

        // Call addTwoNumbers()
        ListNode result = solution.addTwoNumbers(l1, l2);

        System.out.println("Result:");
        printList(result);
    }
}