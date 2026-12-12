package LinkedList.leetcode;

import java.util.ArrayList;
import java.util.List;

//Q: https://leetcode.com/problems/palindrome-linked-list/description/
public class PalindromeLL {
    //Implementation of LL given in ques:
    public class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
   }

   //SOLUTION - OPTIMAL - O(n),O(1)
   public boolean issPalindrome(ListNode head) {
       //edge case
       if(head.next==null){
           return true;
       }
       if(head.next.next==null){
           if(head.val == head.next.val){
               return true;
           }
           return false;
       }
       //1.find the (first) middle of linked list
       //2.reverse the second half
       //3.compare
       ListNode prevNode = mid(head);
       ListNode currentNode = prevNode.next;
       ListNode nextNode = currentNode.next;

       prevNode.next = null;
       prevNode = prevNode.next;

       while(currentNode!=null){
           currentNode.next = prevNode;
           prevNode = currentNode;
           currentNode = nextNode;

           if(nextNode!=null){
               nextNode = nextNode.next;
           }
       }

       ListNode temp1 = head;
       ListNode temp2 = prevNode;

       while(temp1!=temp2 && temp1!=null && temp2!=null){
           if(temp1.val!=temp2.val){
               return false;
           }
           temp1 = temp1.next;
           temp2 = temp2.next;
       }

       return true;
   }

    public static ListNode mid(ListNode head){
        ListNode fast = head;
        ListNode slow = head;
        while(fast.next!=null){
            if(fast.next.next==null){
                return slow;
            }

            fast = fast.next.next;
            slow = slow.next;

        }

        return slow;
    }
    



   //SOLUTION - BRUTE FORCE - O(n),O(n)
   public boolean isPalindrome(ListNode head) {
       if(head.next==null){
           return true;
       }
       //brute force:
       //copy the elements of ll into arraylist then use two pointers
       List<Integer> list = new ArrayList<>();
       ListNode temp = head;

       while(temp!=null){
           list.add(temp.val);
           temp = temp.next;
       }

       int start = 0;
       int end = list.size()-1;

       while(start<=end){
           if(list.get(start) != list.get(end)){
               return false;
           }
           start++;
           end--;
       }

       return true;

   }


}
