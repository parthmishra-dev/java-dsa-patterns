# Java DSA Patterns

My Java data-structures-and-algorithms practice, organised by pattern. Each solution includes complexity notes and a runnable `main` with example cases and expected output in comments.

## Two Pointers (`TwoPointers.java`)

| Problem | Idea | Time | Space |
| --- | --- | --- | --- |
| Two Sum II (sorted) | Opposite ends, move the pointer that fixes the sum | O(n) | O(1) |
| Container With Most Water | Move the shorter wall | O(n) | O(1) |
| Valid Palindrome | Skip non-alphanumerics from both ends | O(n) | O(1) |
| Move Zeroes | Read/write pointers, stable | O(n) | O(1) |

## Sliding Window (`SlidingWindow.java`)

| Problem | Idea | Time | Space |
| --- | --- | --- | --- |
| Maximum Average Subarray I | Fixed window, add right / drop left | O(n) | O(1) |
| Longest Substring Without Repeating Characters | Variable window + set | O(n) | O(min(n, alphabet)) |
| Minimum Size Subarray Sum | Grow until target, then shrink | O(n) | O(1) |
| Longest Substring With At Most K Distinct | Variable window + frequency map | O(n) | O(k) |

## Run

```bash
javac TwoPointers.java && java TwoPointers
javac SlidingWindow.java && java SlidingWindow
```

Requires JDK 17+ (any recent JDK works).

## Author

Parth Mishra — https://github.com/parthmishra-dev
