# 3964. Minimum Lights to Illuminate a Road

**Difficulty:** Medium | **Language:** Java

## Problem
Given a road of length n, each positive lights[i] illuminates positions within lights[i] of i. Zero means no working bulb. Additional bulbs have radius one. Find the minimum number of additional bulbs needed to cover the road.

## Examples
| lights | Output |
|---|---:|
| [0,0,0,0] | 2 |
| [0,0,0,2,0] | 1 |

## Constraints
- 1 <= n <= 100000
- 0 <= lights[i] <= n

## Approach
1. For each working bulb, mark its clipped interval [L,R] with diff[L]++ and diff[R+1]--.
2. Compute prefix sums to identify positions already covered.
3. Scan from left to right. At the first uncovered position i, install a bulb at min(n-1,i+1).
4. Advance past the rightmost position illuminated by that bulb and repeat.

## Dry run
For [0,0,0,0], initial coverage is [false,false,false,false]. Install a bulb at index 1, covering indices 0 through 2. The next uncovered index is 3; install a bulb at index 3. The answer is 2.

## Correctness
The difference array prefix sum counts existing bulbs covering each position. At the first uncovered position i, any feasible completion must install a bulb covering i. Among such bulbs, the greedy choice reaches farthest right. Replacing a bulb covering i in an optimal completion with the greedy bulb cannot lose any necessary coverage to the right of i, and all positions to its left are already covered. Thus an optimal completion exists containing the greedy choice. Repeating this exchange argument proves the minimum count.

## Complexity
- Time: O(n), since each pass is linear.
- Auxiliary space: O(n), for the difference and coverage arrays.
