class Solution:
    def exist(self, board: list[list[str]], word: str) -> bool:
        rows, cols = len(board), len(board[0])
        if len(word) > rows * cols:
            return False

        board_counts = Counter(chain.from_iterable(board))
        word_counts = Counter(word)
        if any(word_counts[ch] > board_counts[ch] for ch in word_counts):
            return False

        # Start from the rarer end of word to reduce initial DFS branching
        if board_counts[word[0]] > board_counts[word[-1]]:
            word = word[::-1]

        word_len = len(word)

        def dfs(r: int, c: int, idx: int) -> bool:
            if board[r][c] != word[idx]:
                return False
            if idx == word_len - 1:
                return True

            temp = board[r][c]
            board[r][c] = "#"

            if (
                (r > 0 and dfs(r - 1, c, idx + 1))
                or (r + 1 < rows and dfs(r + 1, c, idx + 1))
                or (c > 0 and dfs(r, c - 1, idx + 1))
                or (c + 1 < cols and dfs(r, c + 1, idx + 1))
            ):
                board[r][c] = temp
                return True

            board[r][c] = temp
            return False

        return any(
            dfs(r, c, 0)
            for r in range(rows)
            for c in range(cols)
        )