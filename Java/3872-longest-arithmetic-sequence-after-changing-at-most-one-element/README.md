# 3872. Longest Arithmetic Sequence After Changing At Most One Element

[LeetCode Problem](https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/)

**Difficulty:** Medium

## Problem

Given an integer array `nums`, replace at most one element with any integer. Return the maximum length of a contiguous subarray whose consecutive elements have the same difference.

## Examples

| Input | Output | Explanation |
| --- | --- | --- |
| `[9,7,5,10,1]` | `5` | Replace 10 with 3 to obtain `[9,7,5,3,1]`. |
| `[1,2,6,7]` | `3` | Replace 1 with -2 and select `[-2,2,6]`. |

## Approach: Prefix and Suffix Arithmetic Runs

1. Calculate `L[i]`, the longest arithmetic subarray ending at index `i`.
2. Calculate `R[i]`, the longest arithmetic subarray starting at index `i`.
3. Consider the longest run without making any replacement.
4. For each index `i`, consider extending the run to its left or right by replacing `nums[i]`.
5. To join runs across an interior index, the required common difference is `d = (nums[i + 1] - nums[i - 1]) / 2`. This is possible only if the numerator is even. Include a neighboring run only if its difference matches `d`; otherwise, include just the immediate neighbor.
6. Return the largest candidate length.

Every valid subarray either contains no replacement, has a replacement at an endpoint, or has a replacement in its interior. The algorithm checks all three cases.

## Complexity

- **Time Complexity:** O(n) — a constant number of passes over the array.
- **Space Complexity:** O(n) — two arrays of length n.
