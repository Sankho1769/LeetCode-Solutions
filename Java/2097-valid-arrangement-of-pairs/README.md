# 2097. Valid Arrangement of Pairs

**Difficulty:** Hard

[LeetCode problem](https://leetcode.com/problems/valid-arrangement-of-pairs/)

## Problem
Arrange all directed pairs exactly once so that the end of each pair equals the start of the next. A valid arrangement is guaranteed to exist. There are at most 100,000 pairs, with node values between 0 and 10^9.

## Approach: Iterative Hierholzer's Algorithm
Treat each pair as a directed edge. The required arrangement is an Eulerian trail.

1. Build adjacency lists and calculate outdegree minus indegree for each vertex.
2. Start at the vertex with balance +1 if it exists; otherwise start at the first edge's source (Eulerian circuit).
3. Push the starting vertex onto a stack. While the top has unused outgoing edges, consume one and push its destination.
4. When a vertex has no unused outgoing edges, pop it. Consecutive popped vertices describe the trail in reverse, so write their corresponding edges from the end of the result array.

## Examples
| Input | One valid output |
|---|---|
| `[[5,1],[4,5],[11,9],[9,4]]` | `[[11,9],[9,4],[4,5],[5,1]]` |
| `[[1,3],[3,2],[2,1]]` | `[[1,3],[3,2],[2,1]]` |
| `[[1,2],[1,3],[2,1]]` | `[[1,2],[2,1],[1,3]]` |

## Dry run
For example 1, the start is 11 because its balance is +1.

```text
11 -> 9 -> 4 -> 5 -> 1
Pop order: 1, 5, 4, 9, 11
Result: [11,9], [9,4], [4,5], [5,1]
```

## Correctness
The degree condition identifies the required start of an open Eulerian trail; in a circuit any vertex with an outgoing edge is suitable. Hierholzer's algorithm consumes each edge once and finalizes vertices only when they have no remaining outgoing edges. Backtracking splices completed trails into the final Eulerian trail. Since a valid arrangement is guaranteed, all edges are reachable and used, and reversing the pop sequence yields a continuous trail containing every input edge exactly once.

## Complexity
- Expected time: O(n), with expected constant-time HashMap operations.
- Auxiliary space: O(n) for adjacency lists, balances and stack.
- Output space: O(n).

The supplied Java implementation is preserved unchanged.

## Commit message
`feat: add LeetCode 2097 solution`
