# 3545. Minimum Deletions for At Most K Distinct Characters

**Difficulty:** Easy  
**Topics:** String, Greedy, Sorting, Counting

[LeetCode problem](https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/)

## Problem

Given a lowercase English string `s` and an integer `k`, return the minimum number of character deletions needed to leave at most `k` distinct characters.

## Examples

| s | k | Output |
|---|---:|---:|
| `abc` | 2 | 1 |
| `aabb` | 2 | 0 |
| `yyyzz` | 1 | 2 |

## Constraints

- `1 <= s.length <= 16`
- `1 <= k <= 16`
- `s` contains only lowercase English letters.

## Approach: Greedy Frequency Sorting

1. Count occurrences of each letter in an array of size 26.
2. Collect positive frequencies and sort them in ascending order.
3. Let `d` be the number of distinct letters. Remove all occurrences of the `max(0, d - k)` least frequent letters.
4. Sum their frequencies and return the result.

## Dry run

For `s = "yyyzz"`, `k = 1`:

- Frequencies: `y = 3`, `z = 2`.
- Sorted frequencies: `[2, 3]`.
- Distinct letters to remove: `2 - 1 = 1`.
- Delete both occurrences of `z`, leaving `yyy`.
- Answer: `2`.

## Correctness

A letter stops contributing to the distinct count only when all its occurrences are deleted. Partial deletion cannot help reduce the distinct count. If there are `d > k` distinct letters, at least `d - k` entire letter groups must be removed. Since every positive frequency has a positive deletion cost, removing exactly `d - k` groups is sufficient and optimal. Choosing the smallest frequencies minimizes their sum: replacing any selected larger frequency with an unselected smaller frequency cannot increase the cost. Therefore the greedy algorithm returns the minimum number of deletions. If `d <= k`, zero deletions are optimal.

## Complexity

- Time: `O(n + d log d)`, simplified to `O(n)` because `d <= 26`.
- Auxiliary space: `O(n)` for the temporary character array from `toCharArray()`; frequency and list storage are `O(1)` for the fixed alphabet.

## Solution

See `Solution.java` for the Java implementation.
