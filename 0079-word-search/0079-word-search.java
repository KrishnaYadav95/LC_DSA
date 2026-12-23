class Solution {
    public boolean exist(char[][] board, String word) {
        boolean[][] flag = new boolean[board.length][board[0].length];
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (f(board, i, j, word, flag, sb))
                    return true;
            }
        }
        return false;
    }

    boolean f(char[][] board, int row, int col, String word, boolean[][] flag, StringBuilder sb) {
        if (row < 0 || col < 0 || row >= board.length || col >= board[0].length)
            return false;

        if (sb.length() == word.length() && sb.toString().equals(word))
            return true;

        if (!flag[row][col] && board[row][col] == word.charAt(sb.length())) {
            flag[row][col] = true;
            sb.append(board[row][col]);
            

            if (sb.length() == word.length())
                return true;

            if (f(board, row + 1, col, word, flag, sb) ||
                    f(board, row, col + 1, word, flag, sb) ||
                    f(board, row - 1, col, word, flag, sb) ||
                    f(board, row, col - 1, word, flag, sb)) {
                return true;
            }
            flag[row][col] = false;
            sb.deleteCharAt(sb.length() - 1);
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna