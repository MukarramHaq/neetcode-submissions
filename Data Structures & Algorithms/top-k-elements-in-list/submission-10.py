class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        # Store num as the key and then store their occurences as the 
        # value.
        count = {}
        res = []
        
        for num in nums:
            count[num] = 1 + count.get(num, 0)
        
        # How do I get the top k elements?
        # Using bucket sort frequency pattern algorithm

        # Creating Buckets
        # The below line will give us [[], [], [], [], [], []]
        buckets = [[] for _ in range(len(nums) + 1)]

        # We will add the elements in the bucket
        for num, count in count.items():
            buckets[count].append(num)


        for i in range(len(buckets) - 1, 0, -1):
            for num in buckets[i]:
                res.append(num)
                if len(res) == k:
                    return res