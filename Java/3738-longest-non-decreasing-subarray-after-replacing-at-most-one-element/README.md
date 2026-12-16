# 3738. Longest Non-Decreasing Subarray After Replacing at Most One Element

**Difficulty:** Medium | **Language:** Java

[LeetCode problem](https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/)

## Problem
Find the maximum length of a contiguous non-decreasing subarray after replacing at most one array element with any integer.

## Constraints
- 1 <= nums.length <= 100,000
- -1,000,000,000 <= nums[i] <= 1,000,000,000

## Examples
| Input | Output |
|---|---:|
| [1,2,3,1,2] | 4 |
| [2,2,2,2,2] | 5 |
| [1,5,2,3] | 4 |

## Approach: Prefix and suffix DP
`left[i]` is the length of the non-decreasing run ending at i; `right[i]` is the length starting at i. Initialize both to 1 and extend runs when adjacent elements are ordered.

An existing longest run can be extended by replacing one neighboring element, unless it already covers the array. For an interior replacement at i, both neighboring runs can be joined exactly when nums[i-1] <= nums[i+1]. The resulting length is left[i-1] + 1 + right[i+1]. Take the maximum of these possibilities.

## Dry run
For [1,5,2,3], left = [1,2,1,2] and right = [2,1,2,1]. Replacing index 1 with 2 joins the left run [1] and right run [2,3], producing [1,2,2,3] of length 4.

## Correctness
Any optimal subarray either needs no replacement, has its replacement at an endpoint, or has its replacement in the interior. The first two cases are covered by extending a longest existing run by at most one. In the interior case, the unchanged prefix and suffix must each be non-decreasing, and a replacement value between the two adjacent values must exist. The DP arrays give the longest such runs, and the algorithm checks every possible interior replacement. Every candidate is achievable, so the maximum is optimal.

## Complexity
- Time: O(n), using linear passes.
- Auxiliary space: O(n), for two DP arrays.

The input array is not modified.
