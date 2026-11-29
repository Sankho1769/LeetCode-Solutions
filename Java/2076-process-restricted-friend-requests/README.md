# 2076. Process Restricted Friend Requests

**Difficulty:** Hard  
**Topics:** Union Find, Graph, Disjoint Set Union

[LeetCode problem](https://leetcode.com/problems/process-restricted-friend-requests/)

## Problem
Process friend requests in order. Accept a request only if it does not connect any restricted pair, directly or indirectly. Return a boolean for every request.

## Approach
Use DSU with path compression and union by rank. Initially each person is a separate component. For each request, find both component roots. If they match, accept immediately. Otherwise, inspect every restricted pair: if its roots match the two proposed components in either order, reject. If no restriction is violated, merge the components and accept.

## Why it works
Before each request, every restricted pair lies in distinct components. A merge can violate this invariant only when the two endpoints of a restriction belong to the two components being merged. Checking both orientations detects exactly these violations. Accepted requests therefore preserve the invariant, and rejected requests leave connectivity unchanged.

## Examples
| n | restrictions | requests | Output |
|---|---|---|---|
| 3 | [[0,1]] | [[0,2],[2,1]] | [true,false] |
| 3 | [[0,1]] | [[1,2],[0,2]] | [true,false] |
| 5 | [[0,1],[1,2],[2,3]] | [[0,4],[1,2],[3,1],[3,4]] | [true,false,true,false] |

## Complexity
- Time: O(n + q(r+1)α(n)) amortized, where q is the request count, r is the restriction count, and α is the inverse Ackermann function.
- Auxiliary space: O(n), excluding the O(q) output array.

## Constraints
- 2 ≤ n ≤ 1000
- 0 ≤ restrictions.length ≤ 1000
- 1 ≤ requests.length ≤ 1000
- All endpoints are valid and distinct within each pair.
