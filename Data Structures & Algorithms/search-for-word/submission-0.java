
class Solution {
    public boolean exist(char[][] board, String word) {
        HashSet<Integer> visited = new HashSet<>();

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {

                if (backtrack(board, word, i, j, 0, visited)) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean backtrack(char[][] board, String word,
                             int i, int j, int idx,
                             HashSet<Integer> visited) {

        if (idx == word.length()) {
            return true;
        }

        if (i < 0 || j < 0 ||
            i >= board.length || j >= board[0].length) {
            return false;
        }

        int key = i * board[0].length + j;

        if (visited.contains(key) ||
            board[i][j] != word.charAt(idx)) {
            return false;
        }

        visited.add(key);

        boolean found =
            backtrack(board, word, i - 1, j, idx + 1, visited) ||
            backtrack(board, word, i + 1, j, idx + 1, visited) ||
            backtrack(board, word, i, j - 1, idx + 1, visited) ||
            backtrack(board, word, i, j + 1, idx + 1, visited);

        visited.remove(key);

        return found;
    }
}
