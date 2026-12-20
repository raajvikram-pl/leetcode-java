// 1. Approach: Greedy — store all 13 standard and subtractive Roman numeral values in descending order, repeatedly subtracting the largest value <= num and appending its symbol until num reaches 0.
// 2. Time Complexity: O(1) — since num is bounded by 3999, the lookup arrays have a fixed size of 13 and the loop executes a constant number of times.
// 3. Space Complexity: O(1) — uses fixed-size arrays and a StringBuilder storing at most 15 characters (for 3888).

class Solution {
    public String intToRoman(int num) {
        int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] symbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.length && num > 0; i++) {
            while (num >= values[i]) {
                num -= values[i];
                sb.append(symbols[i]);
            }
        }
        return sb.toString();
    }
}