// #intuition: Build strings by adding '(' or ')' only when the parentheses remain valid (never more ')' than '(').
// #approach: Backtracking with char[] buffer; add '(' if open < n, add ')' if close < open, record when length hits 2*n.
// #complexity: Time: O(4^n / sqrt(n)) | Space: O(n) auxiliary
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        backtrack(new char[n * 2], 0, 0, 0, n, result);
        return result;
    }

    private void backtrack(char[] current, int pos, int open, int close, int n, List<String> result) {
        if (pos == current.length) {
            result.add(new String(current));
            return;
        }

        if (open < n) {
            current[pos] = '(';
            backtrack(current, pos + 1, open + 1, close, n, result);
        }

        if (close < open) {
            current[pos] = ')';
            backtrack(current, pos + 1, open, close + 1, n, result);
        }
    }
}