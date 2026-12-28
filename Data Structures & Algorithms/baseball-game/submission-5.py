class Solution:
    def calPoints(self, operations: List[str]) -> int:
        record = []
        for op in operations:
            if op == "D":
                record.append(2 * record[-1])
            elif op == "+":
                record.append(record[-1] + record[-2])
            elif op == "C":
                record.pop()
            else:
                record.append(int(op))
        print(record)
        return sum(record)
            