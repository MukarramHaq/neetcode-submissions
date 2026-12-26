# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution:
    def reorderList(self, head: Optional[ListNode]) -> None:

        # Find the middle
        slow = fast = head
        while fast and fast.next:
            fast = fast.next.next
            slow = slow.next
        list2 = slow.next
        slow.next = None

        #Reverse the second half
        curr = list2
        L = R = None
        while curr:
            R = curr
            curr = curr.next
            R.next = L
            L = R
        

        # Merge the two linked list
        prev = list1 = head
        list2 = L
        while list1 and list2:
            list1 = list1.next
            prev.next = list2
            prev = list2
            list2 = list2.next
            prev.next = list1
            prev = list1
        
        


