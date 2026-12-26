class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        count = {}
        # len(num) = 2 and the list is [7,7] buckets list will be [[], []]
        # valid indices are 0, 1 because Python is zero-based indexing
        # our count = {7: 2}
        buckets = [[] for _ in range(len(nums) + 1)]

        for num in nums:
            count[num] = 1 + count.get(num, 0)
        
        for num, cnt in count.items():
            buckets[cnt].append(num)

        res = []
        for i in range(len(buckets) - 1, 0, -1):
            for num in buckets[i]:
                res.append(num)
                if len(res) == k:
                    return res