# 2104. Sum of Subarray Ranges

**Difficulty:** Medium | **Language:** Java

[LeetCode problem](https://leetcode.com/problems/sum-of-subarray-ranges/)

## Problem
Return the sum of maximum minus minimum over every non-empty contiguous subarray.

## Constraints
- 1 <= nums.length <= 1000
- -10^9 <= nums[i] <= 10^9

## Examples
| Input | Output |
|---|---:|
| [1,2,3] | 4 |
| [1,3,3] | 4 |
| [4,-2,-3,4,1] | 59 |

## Approach: Running minimum and maximum
For each starting index i, extend the ending index j from i to the end. Update the minimum and maximum using the newly included element, then add their difference to the total.

## Dry run
For [1,2,3]:

| Subarray | Minimum | Maximum | Range |
|---|---:|---:|---:|
| [1] | 1 | 1 | 0 |
| [1,2] | 1 | 2 | 1 |
| [1,2,3] | 1 | 3 | 2 |
| [2] | 2 | 2 | 0 |
| [2,3] | 2 | 3 | 1 |
| [3] | 3 | 3 | 0 |

Total = 4.

## Correctness
For each fixed i, the running minimum and maximum initially equal nums[i]. Extending the subarray by one element updates both extrema correctly. Thus every iteration adds exactly the range of nums[i..j]. Every non-empty contiguous subarray has a unique pair (i,j), so the loops count each exactly once.

## Complexity
- Time: O(n^2), since n(n+1)/2 subarrays are processed in constant time each.
- Auxiliary space: O(1).
- Each range is at most 2,000,000,000, which fits in int under the constraints. The sum requires long.

## Follow-up
An O(n)-time, O(n)-space solution uses monotonic stacks to count how many subarrays assign each element as their maximum and minimum, with asymmetric tie-breaking for duplicates. Subtract the sum of minimum contributions from the sum of maximum contributions. The supplied Java implementation retains the quadratic approach.
