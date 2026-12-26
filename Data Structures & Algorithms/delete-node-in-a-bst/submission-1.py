# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def deleteNode(self, root: Optional[TreeNode], key: int) -> Optional[TreeNode]:
        curr = root
        parent = None

        # Find the target Node
        while curr and curr.val != key:
            parent = curr

            if key < curr.val:
                curr = curr.left
            else:
                curr = curr.right
        
        if not curr:
            return root
        
        # Handle node with 2 children
        if curr.left and curr.right:
            predecessor = curr.left
            predecessorParent = curr

            while predecessor.right:
                predecessorParent = predecessor
                predecessor = predecessor.right
            
            curr.val = predecessor.val

            curr = predecessor
            parent = predecessorParent
        
        # Handle node with 0 or 1 child
        if curr.left:
            child = curr.left
        else:
            child = curr.right

        # Delete the pointer
        if parent is None:
            root = child
        elif parent.left is curr:
            parent.left = child
        else:
            parent.right = child

        return root
            
                