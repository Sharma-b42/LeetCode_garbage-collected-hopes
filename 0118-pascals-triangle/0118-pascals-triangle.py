class Solution:
    def generate(self, numRows: int) -> list[list[int]]:
        triangle: list[list[int]] = []

        for i in range(numRows):
            row = [1] * (i + 1)
            for j in range(1, i):
                prev = triangle[i - 1]
                row[j] = prev[j - 1] + prev[j]
            triangle.append(row)

        return triangle
      