# 3884. First Matching Character From Both Ends

**Difficulty:** Easy

[LeetCode problem](https://leetcode.com/problems/first-matching-character-from-both-ends/)

## Problem
Return the smallest index `i` for which `s[i] == s[n - i - 1]`, or `-1` if none exists.

## Approach: Mirrored Character Comparison
Scan from left to right, comparing each character with its mirror. Return immediately upon finding a match. Since indices are visited in increasing order, the first match is the smallest valid index. If the scan ends without a match, return -1.

For an odd-length string, the middle character always matches itself.

## Examples

| Input | Output |
|---|---:|
| `abcacbd` | 1 |
| `abc` | 1 |
| `abcdab` | -1 |

## Dry run

For `abcacbd`:
- Index 0: `a` versus `d` — different.
- Index 1: `b` versus `b` — match. Return 1.

## Complexity
- Time: O(n)
- Auxiliary space: O(1)

## Optimization
The original implementation is preserved. The loop can optionally stop at `i < (n + 1) / 2`, because later comparisons repeat earlier ones.

## Constraints
- 1 <= s.length() <= 100
- Lowercase English letters only.
