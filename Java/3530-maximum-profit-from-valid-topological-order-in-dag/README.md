# 3530. Maximum Profit from Valid Topological Order in DAG

[LeetCode problem](https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/) | Hard

## Problem
Choose a valid topological ordering of a DAG to maximize the sum of each node's score multiplied by its 1-based position. Every edge must point from an earlier node to a later node.

## Constraints
- 1 <= n <= 22
- 1 <= score[i] <= 100000
- 0 <= edges.length <= n * (n - 1) / 2
- The graph is acyclic, with distinct edges and no self-loops.

## Examples
| n | edges | score | Output |
|---|---|---|---|
| 2 | [[0,1]] | [2,3] | 8 |
| 3 | [[0,1],[0,2]] | [1,6,3] | 25 |

## Approach: Bitmask DP
1. If there are no edges, sort scores in ascending order and compute the weighted sum.
2. Build `pre[v]`, the bitmask of direct predecessors of node v.
3. Initialize `dp[0] = 0` and all other states to -1 (unreachable).
4. For every reachable mask, the next position is `bitCount(mask) + 1`.
5. Enumerate unset bits. A node v is eligible when `(mask & pre[v]) == pre[v]`.
6. Update `dp[mask | (1 << v)]` with the maximum of its current value and `dp[mask] + pos * score[v]`.
7. Return the full-mask value.

## Dry run
For edges 0 -> 1 and 0 -> 2, scores [1,6,3]:

| Mask (binary) | Processed nodes | Best profit |
|---|---|---:|
| 000 | None | 0 |
| 001 | 0 | 1 |
| 011 | 0,1 | 13 |
| 101 | 0,2 | 7 |
| 111 | All | max(13 + 9, 7 + 18) = 25 |

Optimal order: [0,2,1].

## Correctness
Every transition appends a node whose predecessors are already processed, so every reachable state corresponds to a valid topological prefix. Conversely, every valid topological order can be constructed by these transitions. Future eligibility and position depend only on the processed set, not its internal ordering. Thus retaining only the best profit per mask loses no optimal solution. Since adding a bit strictly increases the mask, all incoming transitions are processed before a state is expanded. By induction, the full-mask state contains the optimal profit.

Without edges, swapping adjacent scores a > b at positions p and p+1 increases profit by a-b. Repeated swaps establish that ascending order is optimal.

## Complexity
- General case: O(n * 2^n + E) time, O(2^n + n) auxiliary space, where E is the edge count.
- No edges: O(n log n) time for sorting. This branch sorts the input score array in place.
- At n=22, the DP array contains 4,194,304 integers (16 MiB of element storage).
- Maximum possible profit is 100000 * 22 * 23 / 2 = 25,300,000, so int is sufficient.
