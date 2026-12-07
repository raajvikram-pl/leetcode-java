// Approach: Greedy (Left-to-Right Scan)
// Time Complexity: O(n) - Single pass over the string of length n.
//   Space Complexity: O(1) - Constant extra space used.
class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                // 1. Greedy choice: try placing a bucket to the right (i + 1)
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    i += 2; // Skip i + 1 (bucket) and i + 2 (already fed by this bucket)
                } 
                // 2. Fallback: place a bucket to the left (i - 1)
                else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                } 
                // 3. Trapped on both sides: impossible to feed
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}