# 2086. Minimum Number of Food Buckets to Feed the Hamsters

**Difficulty:** Medium | **Topics:** String, Greedy

[LeetCode problem](https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/)

## Problem
Place buckets only at empty positions (`.`) so every hamster (`H`) has a bucket immediately to its left or right. Return the minimum number of buckets, or -1 if impossible.

## Examples

| Input | Output |
|---|---:|
| `H..H` | 2 |
| `.H.H.` | 1 |
| `.HHH.` | -1 |
| `H` | -1 |
| `...` | 0 |

## Approach: Greedy pattern matching
1. Pad the string with `H` at both ends. A run of three `H` characters means a real hamster has no adjacent empty position.
2. Count hamsters by removing all `H` characters and measuring the length difference.
3. Count non-overlapping literal `H.H` patterns using `String.replace`. Each such pattern saves one bucket.
4. Return the hamster count minus the shared-bucket count.

## Dry run
For `.H.H.`, there are two hamsters and one `H.H` pattern. A bucket at index 2 feeds both, so the answer is 2 - 1 = 1.

## Correctness
If a hamster has no empty neighbor, feeding it is impossible; padding detects exactly these cases. Otherwise, every hamster can be fed individually. A bucket can feed at most two hamsters, and sharing is possible exactly for `H.H`. Possible sharing edges form disjoint paths of hamsters spaced two positions apart. Choosing the leftmost available edge on each path gives a maximum matching: a path of k hamsters admits at most floor(k/2) disjoint pairs, and the greedy choice achieves this bound. Java's literal replacement selects these non-overlapping patterns from left to right. Every unmatched hamster can be fed using an adjacent empty position; if two unmatched hamsters shared a position, the matching would not be maximal. Thus the count minus the number of pairs is optimal.

## Complexity
- Time: O(n).
- Auxiliary space: O(n), due to temporary strings.

## Implementation
See `Solution.java`. The supplied implementation is preserved unchanged.
