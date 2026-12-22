
import java.util.*;

class Solution {

    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word;
    }

    public List<String> findWords(char[][] board, String[] words) {

        List<String> ans = new ArrayList<>();

        TrieNode root = new TrieNode();

        // Step 1: Insert all words into Trie
        for (String word : words) {

            TrieNode node = root;

            for (char ch : word.toCharArray()) {

                int index = ch - 'a';

                if (node.children[index] == null) {
                    node.children[index] = new TrieNode();
                }

                node = node.children[index];
            }

            node.word = word;
        }

        int m = board.length;
        int n = board[0].length;

        // Step 2: Start DFS from every cell
        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                dfs(board, i, j, root, ans);
            }
        }

        return ans;
    }

    public void dfs(char[][] board, int i, int j,
                    TrieNode node, List<String> ans) {

        // Boundary check
        if (i < 0 || j < 0 ||
            i >= board.length || j >= board[0].length) {
            return;
        }

        char ch = board[i][j];

        // Already visited cell
        if (ch == '#') {
            return;
        }

        int index = ch - 'a';

        // Character not present in Trie
        if (node.children[index] == null) {
            return;
        }

        TrieNode next = node.children[index];

        // Word found
        if (next.word != null) {

            ans.add(next.word);

            next.word = null;
        }

        // Mark current cell as visited
        board[i][j] = '#';

        // Search in four directions
        dfs(board, i + 1, j, next, ans);
        dfs(board, i - 1, j, next, ans);
        dfs(board, i, j + 1, next, ans);
        dfs(board, i, j - 1, next, ans);

        // Restore original character
        board[i][j] = ch;

        // Remove useless Trie branch
        if (isEmpty(next)) {
            node.children[index] = null;
        }
    }

    public boolean isEmpty(TrieNode node) {

        if (node.word != null) {
            return false;
        }

        for (TrieNode child : node.children) {

            if (child != null) {
                return false;
            }
        }

        return true;
    }
}
