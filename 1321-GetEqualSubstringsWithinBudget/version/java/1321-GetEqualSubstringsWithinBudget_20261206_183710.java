// Last updated: 6/12/2026, 6:37:10 pm
class Solution {
    public int equalSubstring(String s, String t,
                          int maxCost) {

    int left = 0;

    int cost = 0;

    int ans = 0;

    for (int right = 0; right < s.length(); right++) {

        // Add current conversion cost
        cost += Math.abs(
            s.charAt(right) - t.charAt(right)
        );

        // Shrink until budget is satisfied
        while (cost > maxCost) {

            cost -= Math.abs(
                s.charAt(left) - t.charAt(left)
            );

            left++;
        }

        // Current window is valid
        ans = Math.max(ans, right - left + 1);
    }

    return ans;
}
}