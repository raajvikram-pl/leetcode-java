/* Time Complexity: O(n) — Each digit is processed once.
 Space Complexity: O(n) — Character array stores the string.
 Replace every digit at an odd index with a shifted character.
 Use ASCII values to calculate the new character efficiently.*/

class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();

        for (int i = 1; i < arr.length; i += 2) {
            int shift = arr[i] - '0';
            arr[i] = (char) (arr[i - 1] + shift);
        }

        return new String(arr);
    }
}