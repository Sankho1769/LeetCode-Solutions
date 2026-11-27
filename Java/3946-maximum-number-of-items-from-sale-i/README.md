# 3946. Maximum Number of Items From Sale I

**Difficulty:** Medium

## Problem

Maximize the total purchased and free item copies within a budget. The first purchase of an item type grants one free copy of every other type whose factor is divisible by its factor. Further purchases grant no additional free copies.

## Approach: Knapsack Dynamic Programming

1. Count the item types divisible by each factor in `mult`. This includes the purchased type itself, so `mult[f]` equals one purchased copy plus its free copies.
2. Let `dp[b]` be the maximum total using processed types with cost at most `b`.
3. Clone the previous DP array to allow skipping the current type. Use the previous array to award the first-purchase benefit only once.
4. Iterate budgets in ascending order to allow unlimited additional copies, each worth one item. Any transition buying a copy without claiming the first-purchase benefit is dominated by the corresponding first-purchase transition because `mult[f] >= 1`.
5. Return the maximum DP value.

## Examples

| Items | Budget | Output |
|---|---:|---:|
| `[[6,2],[2,6],[3,4]]` | 9 | 4 |
| `[[2,4],[3,2],[4,1],[6,4],[12,4]]` | 8 | 10 |

## Complexity

Let `n` be the number of types, `B` the budget and `F = 1500` the factor limit.

- Time: O(n(F + B)).
- Auxiliary space: O(F + B), excluding input.

## Constraints

- 1 <= n <= 1000
- 1 <= factor, price, budget <= 1500
