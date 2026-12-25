# 672. Bulb Switcher II

**Difficulty:** Medium  
**Topics:** Math, Bit Manipulation, Enumeration

[LeetCode problem](https://leetcode.com/problems/bulb-switcher-ii/)

## Problem

Initially all n bulbs are on. Four buttons flip all bulbs, even-indexed bulbs (1-based labels), odd-indexed bulbs, or bulbs with labels 3k + 1, respectively. Return the number of distinct configurations reachable after exactly `presses` button presses.

## Constraints

- 1 <= n <= 1000
- 0 <= presses <= 1000

## Examples

| n | presses | Output |
|---|---|---|
| 1 | 1 | 2 |
| 2 | 1 | 3 |
| 3 | 1 | 4 |
| 3 | 2 | 7 |
| 3 | 3 | 8 |

## Approach: Mathematical Case Analysis

Button operations commute, and pressing a button twice cancels its effect. Thus each button only needs a parity bit. A parity mask with w set bits is reachable after m presses exactly when w <= m and (m - w) is even: any remaining presses can be added in pairs.

For parity bits a, b, c, d corresponding to buttons 1 through 4, the flip bits at positions 1, 2, 3 are a XOR c XOR d, a XOR b, and a XOR c. Position 4 is the XOR of these three flip bits; positions 5 and 6 repeat positions 3 and 2. The pattern repeats every six bulbs. Therefore the first three bulbs determine the whole configuration for n >= 3.

Enumerating the 16 parity masks and counting distinct projected configurations gives:

| Bulbs | 0 presses | 1 press | 2 presses | 3 or more |
|---|---|---|---|---|
| 1 | 1 | 2 | 2 | 2 |
| 2 | 1 | 3 | 4 | 4 |
| >= 3 | 1 | 4 | 7 | 8 |

For m >= 3, all eight masks of the required parity are reachable (odd masks have weight 1 or 3; even masks have weight 0, 2 or 4, and even m >= 4). Their distinct configurations give the final column. The implementation directly returns the corresponding table entry.

## Dry run

For n = 3 and presses = 1, the four buttons produce 000, 101, 010 and 011, where 1 means on. All four are distinct, so the answer is 4.

## Complexity

- Time: O(1), a fixed number of comparisons.
- Auxiliary space: O(1), no additional data structures.
