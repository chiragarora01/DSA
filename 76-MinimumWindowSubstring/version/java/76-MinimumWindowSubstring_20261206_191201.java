// Last updated: 6/12/2026, 7:12:01 pm
class Solution {
public String minWindow(String s, String t) {

    if (t.isEmpty() || t.length() > s.length()) {

        return "";
    }

    // Original problem uses English letters
    int[] need = new int[128];

    for (char ch : t.toCharArray()) {

        need[ch]++;
    }

    int remaining = t.length();

    int left = 0;

    int bestStart = 0;

    int bestLength = Integer.MAX_VALUE;

    for (int right = 0; right < s.length(); right++) {

        char ch = s.charAt(right);

        // This character was still needed
        if (need[ch] > 0) {

            remaining--;
        }

        // Extra characters can make count negative
        need[ch]--;

        // Current window contains all required chars
        while (remaining == 0) {

            int length = right - left + 1;

            if (length < bestLength) {

                bestLength = length;

                bestStart = left;
            }

            // Remove left character
            char removed = s.charAt(left);

            need[removed]++;

            // A required character is now missing
            if (need[removed] > 0) {

                remaining++;
            }

            left++;
        }
    }

    if (bestLength == Integer.MAX_VALUE) {

        return "";
    }

    return s.substring(
        bestStart,
        bestStart + bestLength
    );
}
}