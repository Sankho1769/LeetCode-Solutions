# 2088. Count Fertile Pyramids in a Land

**Difficulty:** Hard | **Topics:** Matrix, Dynamic Programming

[LeetCode problem](https://leetcode.com/problems/count-fertile-pyramids-in-a-land/)

## Problem
Count all completely fertile upright and inverted pyramids of height at least two in a binary grid. Each successive row away from the apex expands by one cell on each side.

Constraints: 1 <= m, n <= 1000; m*n <= 100000; cells are 0 or 1.

## Examples
- `[[0,1,1,0],[1,1,1,1]]` -> `2`
- `[[1,1,1],[1,1,1]]` -> `2`
- `[[1,1,1,1,0],[1,1,1,1,1],[1,1,1,1,1],[0,1,0,0,1]]` -> `13`

## Approach: Rolling dynamic programming
Scan from top to bottom to count inverse pyramids. For a fertile cell, its maximum height is `1 + min(previous[c-1], previous[c], previous[c+1])`. Barren cells have height zero; boundary fertile cells have height one. A height H contributes H-1 pyramids. Reverse a shallow copy of the row array and repeat to count upright pyramids. The original grid is not modified.

## Dry run
For a 2-by-3 all-fertile grid:

```text
Grid       DP heights
1 1 1      1 1 1
1 1 1      1 2 1
```

The second row contributes one inverse pyramid. Reversing the grid contributes one upright pyramid, giving 2.

## Correctness
A fertile apex supports height h >= 2 exactly when the three neighboring positions in the preceding row support height at least h-1: the union of their triangular regions covers the entire required triangle above the apex. This proves the recurrence by induction on rows. Every height from 2 through the maximum is valid, and each plot has a unique apex, so adding height minus one counts each plot once. Row reversal bijectively exchanges upright and inverse pyramids, hence the two passes count all plots.

## Complexity
- Time: O(m*n).
- Auxiliary space: O(m+n), including the shallow row-array clone and two length-n DP arrays.
- DP working space alone: O(n).

## Implementation
See `Solution.java`. The supplied algorithm is unchanged; Java utility imports were added.
