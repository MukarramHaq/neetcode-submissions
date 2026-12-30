# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class Solution:
    def levelOrder(self, root: Optional[TreeNode]) -> List[List[int]]:
        res = []

        if not root:
            return []
        
        q = deque()
        q.append(root)
        while q:
            s = len(q)
            innerList = []
            
            for i in range(s):
                node = q[0]
                innerList.append(node.val)
                q.popleft()
                if node.left:
                    q.append(node.left)
                if node.right:
                    q.append(node.right)
            res.append(innerList)
        return res