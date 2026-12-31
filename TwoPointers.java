import java.util.Arrays;

/** Two-pointer pattern practice (opposite ends / same direction). */
public class TwoPointers {

    /** Two Sum II: sorted array, return 1-based indices. Time O(n), space O(1). */
    public static int[] twoSumSorted(int[] numbers, int target) {
        int left = 0, right = numbers.length - 1;
        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) return new int[] {left + 1, right + 1};
            if (sum < target) left++; else right--;
        }
        return new int[0];
    }

    /** Container With Most Water. Time O(n), space O(1). */
    public static int maxArea(int[] height) {
        int left = 0, right = height.length - 1, best = 0;
        while (left < right) {
            int area = Math.min(height[left], height[right]) * (right - left);
            best = Math.max(best, area);
            if (height[left] < height[right]) left++; else right--;
        }
        return best;
    }

    /** Valid Palindrome (alphanumeric, case-insensitive). Time O(n), space O(1). */
    public static boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) left++;
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) right--;
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) return false;
            left++; right--;
        }
        return true;
    }

    /** Move Zeroes in place, stable. Time O(n), space O(1). */
    public static void moveZeroes(int[] nums) {
        int write = 0;
        for (int read = 0; read < nums.length; read++) {
            if (nums[read] != 0) nums[write++] = nums[read];
        }
        while (write < nums.length) nums[write++] = 0;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSumSorted(new int[] {2, 7, 11, 15}, 9))); // [1, 2]
        System.out.println(maxArea(new int[] {1, 8, 6, 2, 5, 4, 8, 3, 7}));            // 49
        System.out.println(isPalindrome("A man, a plan, a canal: Panama"));             // true
        int[] nums = {0, 1, 0, 3, 12}; moveZeroes(nums);
        System.out.println(Arrays.toString(nums));                                      // [1, 3, 12, 0, 0]
    }
}
