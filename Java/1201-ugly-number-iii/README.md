# 1201. Ugly Number III

**Difficulty:** Medium

[LeetCode problem](https://leetcode.com/problems/ugly-number-iii/)

## Problem
Find the nth positive integer divisible by a, b, or c.

## Approach
Compute pairwise LCMs and the combined LCM L. Inclusion-exclusion gives the count of qualifying integers up to x:

`C(x) = x/a + x/b + x/c - x/lcm(a,b) - x/lcm(a,c) - x/lcm(b,c) + x/L`

All divisions are integer divisions. Every interval of length L contains C(L) ugly numbers. Estimate the answer as floor(n * L / C(L)), using BigInteger to avoid overflow. Round down to the nearest ugly number, then move to the next or previous ugly number until its rank is n.

## Correctness
The count is exact by inclusion-exclusion. Each correction moves to the adjacent distinct ugly number, changing the count by exactly one. The loop terminates at rank n. The difference between C(x) and x*C(L)/L is bounded by a constant because each of the seven floor terms has error less than one. Rounding down to an ugly number preserves the count, so only a constant number of corrections is needed.

## Complexity
- Time: O(log M) arithmetic operations for GCD, where M = max(a,b,c), with constant correction steps and bounded-width BigInteger arithmetic under the constraints.
- Auxiliary space: O(log M) recursive GCD stack; other storage is constant under the constraints.

## Examples
| n | a | b | c | Output |
|---|---|---|---|---|
| 3 | 2 | 3 | 5 | 4 |
| 4 | 2 | 3 | 4 | 6 |
| 5 | 2 | 11 | 13 | 10 |

## Constraints
- 1 <= n,a,b,c <= 10^9
- a*b*c <= 10^18
- Answer <= 2*10^9

## Commit
`feat: add LeetCode 1201 solution`
