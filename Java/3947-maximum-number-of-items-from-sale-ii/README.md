# 3947. Maximum Number of Items From Sale II

**Difficulty:** Medium

## Problem
Maximize purchased and free item copies within a budget. Each purchased copy can earn at most one free copy of a different item whose factor is divisible by its factor. Each ordered pair can earn a free copy only once.

## Approach
1. Count items by factor and use a sieve of multiples to compute eligible recipients.
2. Each item type has `mult[f] - 1` promotional purchases, each yielding two copies.
3. Find the minimum regular purchase price and sort promotional purchases by price.
4. Buy the cheapest promotional copies first, provided their price is at most twice the minimum regular price.
5. Spend the remaining budget on regular copies at the minimum price.

## Why it works
For a fixed number of promotional purchases, choosing the cheapest available promotions minimizes cost. Adding a promotion costing at most twice the cheapest regular price displaces at most two regular copies, so the total cannot decrease. More expensive promotions can be replaced by two cheaper regular copies. Thus the greedy selection is optimal.

## Examples
| Items | Budget | Output |
|---|---:|---:|
| `[[1,6],[2,4],[3,5]]` | 19 | 5 |
| `[[2,8],[1,10],[6,6],[4,12],[5,20],[5,17]]` | 35 | 7 |

## Complexity
- Time: O(n log n), for the multiples sieve and sorting.
- Auxiliary space: O(n).

## Commit
`feat: add LeetCode 3947 solution`
