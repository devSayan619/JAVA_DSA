package org.java.twoPointer;

public class RemDupSortList 
{
	public static void main(String[] args) 
	{
		ListNode node3 = new ListNode(2);
		ListNode node4 = new ListNode(2,node3);
		ListNode node2 = new ListNode(1, node4);
		ListNode head = new ListNode(1, node2);
		
		ListNode ans = deleteDuplicates(head); 
		ListNode.printList(ans);
		
		
		/* 
		 * 1->2->2->3->4->4
		 * 0
		 * 0
		 * */
	}
	public static ListNode deleteDuplicates(ListNode head)
	{
		if(head==null || head.next==null)
		{
			return head;
		}
		/*

		ListNode prev = head;
		ListNode nextNode= head.next;
		
		while( nextNode!=null )
		{
			if(nextNode.val == prev.val)
			{
				prev.next=nextNode.next;
				nextNode = nextNode.next;
			}
			else
			{
				prev=prev.next;
				nextNode=nextNode.next;
			}
		}
		
		return head;
		*/
		
		ListNode cp = head;
		
		while(head != null)
		{
			if(head.next!=null &&head.val==head.next.val)
			{
				head.next = head.next.next;
			}
			else
			{
				head= head.next;
			}
		}
		return cp;
		
	}
}
