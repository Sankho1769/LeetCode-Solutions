# 2295. Replace Elements in an Array

**Difficulty:** Medium | **Topics:** Array, HashMap, Reverse Traversal

[LeetCode problem](https://leetcode.com/problems/replace-elements-in-an-array/)

## Problem
Apply each replacement in order to an array of distinct positive integers. The old value always exists and the new value is absent at the time of replacement. Return the final array.

## Examples
- `nums = [1,2,4,6], operations = [[1,3],[4,7],[6,1]]` → `[3,2,7,1]`
- `nums = [1,2], operations = [[1,3],[2,1],[3,2]]` → `[2,1]`

## Constraints
- 1 ≤ n, m ≤ 100,000
- Values range from 1 to 1,000,000.
- All initial values are distinct; each operation preserves distinctness.

## Approach: Reverse HashMap
Process operations backwards. For each replacement `a -> b`, store the final destination of `b` as the final destination of `a`, defaulting to `b` if it has no mapping. Then apply the resulting map to the original array.

## Dry run
For example 2:

| Reverse operation | Updated mapping |
|---|---|
| 3 → 2 | 3 → 2 |
| 2 → 1 | 2 → 1 |
| 1 → 3 | 1 → 2 |

The original values 1 and 2 become 2 and 1 respectively.

## Correctness
After processing a suffix of operations, the map describes the final destination of any starting value under that suffix (unmapped values remain unchanged). Prepending an operation `a -> b` changes only the destination of `a`, which must now equal the suffix destination of `b`. This maintains the invariant. After all operations, applying the map to each original element therefore produces exactly the required array.

## Complexity
- Expected time: O(n + m), using expected constant-time HashMap operations.
- Auxiliary space: O(m), for at most m mapping entries.

The implementation modifies the input array in place and returns it. The original algorithm is preserved; only the Java imports were added.
