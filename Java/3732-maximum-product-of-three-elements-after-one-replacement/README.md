# 3732. Maximum Product of Three Elements After One Replacement

**Difficulty:** Medium | **Topics:** Array, Greedy, Math

[LeetCode problem](https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/)

## Problem
Replace exactly one element with an integer in [-100000, 100000]. Return the maximum product of three elements at distinct indices.

## Constraints
- 3 <= nums.length <= 100000
- -100000 <= nums[i] <= 100000

## Examples
| Input | Output |
|---|---:|
| [-5,7,0] | 3500000 |
| [-4,-2,-1,-3] | 1200000 |
| [0,10,0] | 0 |

## Approach
Track the two largest absolute values in one pass. Replace an element at a third index with 100000 or -100000 so the product is nonnegative. Return the product of the two magnitudes and 100000.

## Dry run
For [-5,7,0]:

| Value | Largest magnitude | Second largest |
|---|---:|---:|
| -5 | 5 | 0 |
| 7 | 7 | 5 |
| 0 | 7 | 5 |

Replace 0 with -100000: (-5) * 7 * (-100000) = 3500000.

## Correctness
Let a and b be the largest two magnitudes at distinct original indices. Every triple after replacement contains at least two unchanged elements, whose magnitude product is at most a*b. The third magnitude is at most 100000. Thus no product exceeds a*b*100000. Since there are at least three indices, choose a third index to replace and choose its sign to make the product nonnegative. This attains the upper bound, including when b is zero.

## Complexity
- Time: O(n), one scan.
- Auxiliary space: O(1).
- Java long safely holds the maximum product of 10^15.

## Solution
See `Solution.java`. The input array is not modified.
