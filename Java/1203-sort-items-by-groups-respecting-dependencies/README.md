# 1203. Sort Items by Groups Respecting Dependencies

**Difficulty:** Hard  
**Language:** Java  
**Topics:** Graph, BFS, Topological Sort

[LeetCode problem](https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/)

## Problem
Return a permutation of all items such that every prerequisite appears before its dependent item and all items in each group are contiguous. Return an empty array if no valid ordering exists.

## Approach: Two-Level Topological Sort
1. Assign each ungrouped item its own group.
2. Build an item graph with an edge from each prerequisite to its dependent item.
3. Build a group graph for dependencies crossing group boundaries.
4. Apply Kahn's algorithm to both graphs: enqueue zero-indegree vertices, remove them, and decrement their neighbors' indegrees. If not all vertices are processed, a cycle exists.
5. Bucket the sorted items by group and concatenate the buckets in topological group order.

## Why it works
Within a group, the item topological order preserves all internal dependencies. Across groups, the group topological order ensures every prerequisite group precedes its dependent group. Concatenating the buckets guarantees contiguity. A cycle in either graph prevents a valid ordering. Parallel group edges are safe because every edge increments and later decrements indegree separately.

## Examples
- `n = 8, m = 2, group = [-1,-1,1,0,0,1,0,-1]`, `beforeItems = [[],[6],[5],[6],[3,6],[],[],[]]`: one valid output is `[6,3,4,1,5,2,0,7]`.
- Same groups with `beforeItems = [[],[6],[5],[6],[3],[],[4],[]]`: output `[]` because of a cycle.

## Complexity
Let E be the total number of prerequisite relations. The number of groups after assignment is at most m+n.
- Time: O(n + m + E).
- Auxiliary space: O(n + m + E).

## Notes
The implementation modifies the input `group` array to assign new group IDs. Multiple valid output orders are possible.

## Commit message
`feat: add LeetCode 1203 solution`
