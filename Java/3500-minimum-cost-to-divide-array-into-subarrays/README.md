# 3500. Minimum Cost to Divide Array Into Subarrays

**Difficulty:** Hard | **Language:** Java

[LeetCode problem](https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/)

## Problem
Partition `nums` into nonempty contiguous subarrays. For the p-th subarray covering indices l through r, its cost is `(sum(nums[0..r]) + k*p) * sum(cost[l..r])`. Minimize the total cost.

Constraints: 1 <= n <= 1000; all array values and k are between 1 and 1000; both arrays have length n.

## Approach
Let N[j] be the sum of the first j numbers and S[i] the sum of costs from index i to the end. Set dp[0] = 0. For each j from 1 to n, compute:

`dp[j] = min(dp[i] + (N[j] - N[i] + k) * S[i])` for 0 <= i < j.

Return dp[n]. Use long for sums and products.

## Why it works
For partition boundaries 0 = b0 < b1 < ... < bt = n, the original cost of block p is `(N[bp] + k*p) * (S[b(p-1)] - S[bp])`. Write the first factor as the sum of `(N[bq] - N[b(q-1)] + k)` over q = 1 through p. Swapping the summation order gives the total transformed cost as the sum of `(N[bq] - N[b(q-1)] + k) * S[b(q-1)]` over all blocks q. Thus each transformed block cost depends only on its boundaries, not its ordinal. The DP considers every possible last block and combines it with an optimal transformed prefix. Induction on j establishes optimality; at j = n the transformed and original totals coincide.

## Examples
- nums = [3,1,4], cost = [4,6,6], k = 1 -> 110
- nums = [4,8,5,1,14,2,2,12,1], cost = [7,2,8,4,2,2,1,1,2], k = 7 -> 985

## Dry run
For example 1, N = [0,3,4,8], S = [16,12,6,0]. The DP values are [0,64,80,110]. The optimal last block starts at index 2, giving 80 + (8-4+1)*6 = 110. The transformed prefix cost 80 is not the original first-block cost (50); the full totals are equal.

## Complexity
- Time: O(n^2), considering all partition boundaries.
- Auxiliary space: O(n), for three arrays.
