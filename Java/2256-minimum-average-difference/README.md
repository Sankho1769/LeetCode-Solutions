# 2256. Minimum Average Difference

[LeetCode problem](https://leetcode.com/problems/minimum-average-difference/) | Medium

## Problem
Find the smallest index minimizing the absolute difference between the floor average of the prefix ending at that index and the floor average of the remaining suffix. An empty suffix has average zero.

## Constraints
- 1 <= nums.length <= 100,000
- 0 <= nums[i] <= 100,000

## Examples
- `[2,5,3,9,5,3]` → `3`
- `[0]` → `0`

## Approach: Running prefix and suffix sums
1. Compute the total sum into `rightSum`.
2. Move each element from `rightSum` to `leftSum` as the index advances.
3. Compute both integer averages, treating an empty suffix as zero.
4. Record the index only when the difference strictly improves.

## Dry run

| Index | Left sum | Right sum | Left average | Right average | Difference |
|---|---:|---:|---:|---:|---:|
| 0 | 2 | 25 | 2 | 5 | 3 |
| 1 | 7 | 20 | 3 | 5 | 2 |
| 2 | 10 | 17 | 3 | 5 | 2 |
| 3 | 19 | 8 | 4 | 4 | 0 |
| 4 | 24 | 3 | 4 | 3 | 1 |
| 5 | 27 | 0 | 4 | 0 | 4 |

Answer: `3`.

## Correctness
After moving nums[i], the left sum contains exactly the first i+1 elements and the right sum contains exactly the remaining elements. Since all elements are nonnegative, Java integer division gives the required floor averages. Every index is evaluated, and updating only on a strict improvement retains the earliest index among equal minima. Therefore the returned index is the required smallest minimizer.

## Complexity
- Time: O(n), two linear passes.
- Auxiliary space: O(1), a fixed number of variables.
- `long` is required for sums that can reach 10^10.

The supplied Java implementation is preserved unchanged.
