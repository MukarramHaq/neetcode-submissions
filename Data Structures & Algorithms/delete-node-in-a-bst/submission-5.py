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

        while curr and curr.val != key:
            parent = curr

            if key < curr.val:
                curr = curr.left
            else:
                curr = curr.right
        
        if not curr:
            return root

        # With 2 children
        if curr.left and curr.right:
            predecessor = curr.right
            predecessorParent = curr

            while predecessor.left:
                predecessorParent = predecessor
                predecessor = predecessor.left
            
            curr.val = predecessor.val

            curr = predecessor
            parent = predecessorParent

        # node with 1 or 0 child
        if curr.left:
            child = curr.left
        else:
            child = curr.right
        
        # deletion
        if parent is None:
            root = child
        elif parent.left is curr:
            parent.left = child
        else:
            parent.right = child

        return root