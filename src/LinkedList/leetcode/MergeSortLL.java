package LinkedList.leetcode;
//Q:
public class MergeSortLL {
    //Implementation of LL given in ques
    public class ListNode{
        int val;
        ListNode next;

        ListNode(){ };
        ListNode(int val){this.val=val;}
        ListNode(int val,ListNode next){this.val=val; this.next=next;}
    }

    public ListNode mergeSort(ListNode head){
        //edge cases handling
        if(head==null || head.next==null){
            return head;
        }
        //find tail of ll
        ListNode temp = head;

        while(temp!=null && temp.next!=null){
            temp = temp.next;
        }

        return helper(head,temp);

    }

    //recursive helper function that actually performs merge sort
    public ListNode helper(ListNode head,ListNode tail){
        //base condition
        if(head == tail){
            return head;
        }

        //find middle node, so we can divide ll in half
        ListNode mid = mid(head,tail);
        //Now we have to break the ll in half by breaking the link bw mid and mid.next
        //but then we will lose access to the right half of ll, so first save the head of
        //the right half then break the link.
        ListNode rightStart = mid.next; //save start of right half
        mid.next = null;  //break the link

        //make left and right function calls
        ListNode leftHalf = helper(head,mid);

        ListNode rightHalf = helper(rightStart,tail);

        //merge the two sorted halves
        return merge(leftHalf,rightHalf);

    }

    //function to merge two sorted linked lists
    public ListNode merge(ListNode head1,ListNode head2){
        ListNode dummy = new ListNode();
        ListNode temp = dummy;

        while(head1!=null && head2!=null){
            if(head1.val <= head2.val){
                temp.next = head1;
                head1 = head1.next;
            }
            else{
                temp.next = head2;
                head2 = head2.next;
            }
            temp = temp.next;
        }
        if(head1!=null){
            temp.next = head1;
        }

        if(head2!=null){
            temp.next = head2;
        }

        return dummy.next;

    }

    //function to find the FIRST middle of linked list
    public ListNode mid(ListNode head,ListNode tail){
        ListNode fast = head;
        ListNode slow = head;

        while(fast!=tail && fast.next!=tail){
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow;
    }
}
