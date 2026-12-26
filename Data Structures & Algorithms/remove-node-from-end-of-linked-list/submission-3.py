# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution:
    def removeNthFromEnd(self, head: Optional[ListNode], n: int) -> Optional[ListNode]:
        # reverse the list
        curr = head
        prev = None
        while curr:
            temp = curr.next
            curr.next = prev
            prev = curr
            curr = temp
        
        head = prev
        
        # Now prev is the head of the reversed Linked List
        fast = head
        slow = None
        while n > 1:
            slow = fast
            fast = fast.next
            n -= 1

        # Remove the nth node
        if slow is None:
            head = fast.next
        else:
            slow.next = fast.next
        fast.next = None

        # reverse again
        c2 = head
        p2 = None
        while c2:
            temp = c2.next
            c2.next = p2
            p2 = c2
            c2 = temp
        head = p2
        return head
        