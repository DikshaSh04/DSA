package LinkedList.leetcode;
//Q: https://leetcode.com/problems/remove-nth-node-from-end-of-list/description/
public class DeleteNthFromEnd {
    //Implementation of LL given in ques
    public class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }

  //SOLUTION:
  public ListNode removeNthFromEnd(ListNode head, int n) {
      //1. traverse till end of list and count total nodes
      ListNode temp = head;
      int count = 0;
      while(temp!=null){
          count++;
          temp = temp.next;
      }

      //EDGE CASE: if total nodes (count) = n, then we have to remove head node and return
      if(count==n){
          head = head.next;
          return head;
      }

      //2.logically, we have to remove node at (count-n)+1 th position
      //so we bring temp back to head and traverse till (count-n)
      temp = head;
      int i = 1;
      while(i < (count-n)){
          temp = temp.next;
          i++;
      }

      //3. now temp is at (count-n)th node, remove the next node
      temp.next = temp.next.next;
      return head;

  }
}
