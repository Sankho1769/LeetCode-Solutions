# 3934. Smallest Unique Subarray

**Difficulty:** Hard

[LeetCode problem](https://leetcode.com/problems/smallest-unique-subarray/)

## Problem

Find the minimum length of a contiguous subarray that occurs exactly once in `nums`. Two subarrays are identical when their lengths and corresponding elements match.

## Approach: Binary Search + Double Rolling Hash

1. Precompute two polynomial prefix hashes and their base powers.
2. Binary search the candidate length from 1 to n.
3. Compute both hashes for every window of that length in constant time and combine them into a single long key.
4. Count the keys using a HashMap. A count of one indicates a unique window, assuming no hash collision.
5. If a unique window exists, search shorter lengths; otherwise search longer lengths.

### Why binary search works

A unique window shorter than the entire array can be extended by one element on at least one side. Any duplicate of that extended window would contain a duplicate of the original window. Therefore existence of a unique window is monotonic in length. The full array is always unique.

Double hashing reduces, but does not eliminate, collision risk. The combined key fits in a Java long under the chosen moduli.

## Examples

| Input | Output |
| --- | --- |
| `[3,3,3]` | 3 |
| `[2,1,2,3,3]` | 1 |
| `[1,1,2,2,1]` | 2 |

## Constraints

- 1 <= nums.length <= 100000
- 1 <= nums[i] <= 100000

## Complexity

- Expected time: O(n log n), with expected constant-time HashMap operations.
- Auxiliary space: O(n).
- Preprocessing: O(n).

## Git commit

`feat: add LeetCode 3934 solution`
