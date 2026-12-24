# 319. Bulb Switcher

**Difficulty:** Medium  
**Topics:** Math, Binary Search, Number Theory

[LeetCode problem](https://leetcode.com/problems/bulb-switcher/)

## Problem

Initially, all n bulbs are off. On round i, toggle every bulb whose position is divisible by i. Return the number of bulbs that remain on after n rounds.

## Constraints

- 0 <= n <= 10^9

## Examples

| Input | Output |
| --- | --- |
| n = 3 | 1 |
| n = 0 | 0 |
| n = 1 | 1 |

## Approach: Binary Search

Bulb x is toggled once for each positive divisor of x. Divisors occur in pairs (d, x/d), except when d*d = x. Thus only perfect squares have an odd number of divisors and remain on. The answer is floor(sqrt(n)).

Binary search over [0, n] finds the largest integer whose square is at most n. If mid*mid equals n, return mid. Otherwise discard the lower half when the square is smaller, or the upper half when it is larger. Use long to avoid overflow when squaring mid.

## Dry Run

For n = 10:

| low | high | mid | mid squared | Action |
| --- | --- | --- | --- | --- |
| 0 | 10 | 5 | 25 | high = 4 |
| 0 | 4 | 2 | 4 | low = 3 |
| 3 | 4 | 3 | 9 | low = 4 |
| 4 | 4 | 4 | 16 | high = 3 |

Return low - 1 = 3. Bulbs 1, 4 and 9 remain on.

## Correctness

The divisor-pair argument establishes that exactly the perfect-square positions remain on. Squaring is strictly increasing over nonnegative integers. Binary search therefore preserves the boundary between feasible and infeasible candidates. An exact match returns the square root; otherwise, when the interval is exhausted, low is the first infeasible integer and low - 1 is the largest feasible integer. Hence the algorithm returns the required number of bulbs.

## Complexity

- Time: O(log(n + 1)) for positive n; constant for n = 0.
- Auxiliary space: O(1).

A shorter alternative is `(int) Math.sqrt(n)`, but the supplied solution uses integer binary search.
