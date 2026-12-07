package LinkedList.leetcode;
//Q: https://leetcode.com/problems/reverse-linked-list/description/
public class ReverseLL{
    //Implementation of LL given in ques
    public class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }

  //SOLUTION
    public ListNode reverseList(ListNode head){
        //EDGE CASE: if size is 0 or 1
        if(head==null || head.next==null){
            return head;
        }

        //1. take three pointers prevNode, currentNode, nextNode
        ListNode prevNode = null;
        ListNode currentNode = head;
        ListNode nextNode = head.next;

        //2. until current node becomes null, keep pointing it to prev node and move further
        while(currentNode!=null){
            currentNode.next = prevNode;
            prevNode = currentNode;
            currentNode = nextNode;

            //avoid nullpointerexception by this condition
            if(nextNode!=null){
                nextNode = nextNode.next;
            }
        }

        //prevNode becomes the new head
        return prevNode;
    }




}
