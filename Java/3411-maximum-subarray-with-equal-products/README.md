# 3411. Maximum Subarray With Equal Products

**Difficulty:** Easy

[Problem](https://leetcode.com/problems/maximum-subarray-with-equal-products/)

## Problem

Find the longest contiguous subarray whose product equals its LCM multiplied by its GCD.

## Approach: Sliding Window + GCD

Every two-element subarray satisfies the identity, so initialize the answer to 2. For a subarray of length at least three, the identity holds exactly when its elements are pairwise coprime: for each prime, the sum of its exponents must equal the maximum plus the minimum exponent. With three or more elements, this requires at most one positive exponent.

Maintain a window of pairwise coprime elements and its product. Before inserting a new element, remove elements from the left while the GCD of the product and the new element exceeds 1. Insert the element and update the maximum window length.

Under the given constraints, the product of a pairwise coprime window divides LCM(1,...,10) = 2520, so integer overflow is not a concern.

## Examples

| Input | Output |
|---|---:|
| `[1,2,1,2,1,1,1]` | 5 |
| `[2,3,4,5,6]` | 3 |
| `[1,2,3,1,4,5,1]` | 5 |

## Complexity

- Time: O(n log M), where M is the maximum element; O(n) for M <= 10. Each element enters and leaves the window at most once.
- Auxiliary space: O(1) under the fixed constraints, including the bounded recursive GCD stack.

## Commit Message

`feat: add LeetCode 3411 solution`
