# 1992. Find All Groups of Farmland

[LeetCode problem](https://leetcode.com/problems/find-all-groups-of-farmland/) | Medium

**Topics:** Array, Matrix, Greedy

## Problem
Given a binary matrix, find every rectangular group of farmland (1). Distinct groups are not four-directionally adjacent. Return each rectangle as `[r1, c1, r2, c2]`, its top-left and bottom-right coordinates. Return an empty array if there is no farmland. Any output order is valid.

## Constraints
- 1 <= m, n <= 300
- Each cell is 0 or 1.
- Every farmland group is rectangular and separated from other groups by four-directional non-adjacency.

## Examples
| Input | Output |
|---|---|
| `[[1,0,0],[0,1,1],[0,1,1]]` | `[[0,0,0,0],[1,1,2,2]]` |
| `[[1,1],[1,1]]` | `[[0,0,1,1]]` |
| `[[0]]` | `[]` |

## Approach: Top-left corner detection
1. Scan the matrix in row-major order.
2. Skip zeros and cells with a fertile neighbor above or to the left.
3. For each remaining cell, walk down its column and right along its row until the rectangle ends.
4. Record the four coordinates and convert the list to an array.

## Dry run
```text
    0 1 2
0   A 0 0
1   0 B B
2   0 B B
```
At (0,0), neither neighbor exists; both boundary walks stop immediately. Record [0,0,0,0]. At (1,1), both neighbors are zero; walk down to row 2 and right to column 2. Record [1,1,2,2]. All other fertile cells have a fertile neighbor above or left and are skipped.

## Correctness
Each rectangle has exactly one cell with no fertile neighbor above or to its left: its top-left corner. Every other cell has at least one such neighbor inside the rectangle. Non-adjacency guarantees that the boundary walks cannot enter another rectangle. Since the group is rectangular, walking down and right from its top-left corner determines its exact bottom-right corner. Thus each group is recorded exactly once, with correct coordinates.

## Complexity
- Time: O(m*n). The main scan visits all cells. For a rectangle of height h and width w, the extra successful boundary steps are h+w-2, bounded by its area h*w. Rectangles are disjoint, so total extra work is O(m*n).
- Auxiliary space: O(1) excluding result storage. The list and returned array require O(k) space for k groups (including temporary list references during conversion).
- Input is not modified.

## Java implementation
See `Solution.java`. The supplied algorithm is unchanged; only required imports were added.
