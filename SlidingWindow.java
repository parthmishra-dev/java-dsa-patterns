import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/** Sliding-window pattern practice (fixed and variable size). */
public class SlidingWindow {

    /** Maximum average subarray of length k. Time O(n), space O(1). */
    public static double maxAverage(int[] nums, int k) {
        int sum = 0;
        for (int i = 0; i < k; i++) sum += nums[i];
        int best = sum;
        for (int i = k; i < nums.length; i++) {
            sum += nums[i] - nums[i - k];
            best = Math.max(best, sum);
        }
        return (double) best / k;
    }

    /** Longest substring without repeating characters. Time O(n), space O(min(n, alphabet)). */
    public static int longestUniqueSubstring(String s) {
        Set<Character> window = new HashSet<>();
        int left = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            while (window.contains(s.charAt(right))) window.remove(s.charAt(left++));
            window.add(s.charAt(right));
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    /** Minimum size subarray with sum >= target (positive numbers). Time O(n), space O(1). */
    public static int minSubArrayLen(int target, int[] nums) {
        int left = 0, sum = 0, best = Integer.MAX_VALUE;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum >= target) {
                best = Math.min(best, right - left + 1);
                sum -= nums[left++];
            }
        }
        return best == Integer.MAX_VALUE ? 0 : best;
    }

    /** Longest substring with at most k distinct characters. Time O(n), space O(k). */
    public static int longestWithAtMostKDistinct(String s, int k) {
        Map<Character, Integer> counts = new HashMap<>();
        int left = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            counts.merge(s.charAt(right), 1, Integer::sum);
            while (counts.size() > k) {
                char c = s.charAt(left++);
                if (counts.merge(c, -1, Integer::sum) == 0) counts.remove(c);
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxAverage(new int[] {1, 12, -5, -6, 50, 3}, 4)); // 12.75
        System.out.println(longestUniqueSubstring("abcabcbb"));              // 3
        System.out.println(minSubArrayLen(7, new int[] {2, 3, 1, 2, 4, 3})); // 2
        System.out.println(longestWithAtMostKDistinct("eceba", 2));          // 3
    }
}
