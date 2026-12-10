class Solution:
    def solveNQueens(self, n: int) -> list[list[str]]:
        results: list[list[str]] = []
        queens: list[int] = []
        cols: set[int] = set()
        main_diag: set[int] = set()  # row - col
        anti_diag: set[int] = set()  # row + col

        def backtrack(row: int) -> None:
            if row == n:
                results.append(
                    ["." * c + "Q" + "." * (n - c - 1) for c in queens]
                )
                return

            for col in range(n):
                d1 = row - col
                d2 = row + col
                if col in cols or d1 in main_diag or d2 in anti_diag:
                    continue

                cols.add(col)
                main_diag.add(d1)
                anti_diag.add(d2)
                queens.append(col)

                backtrack(row + 1)

                queens.pop()
                cols.remove(col)
                main_diag.remove(d1)
                anti_diag.remove(d2)

        backtrack(0)
        return results