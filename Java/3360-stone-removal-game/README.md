# 3360. Stone Removal Game

**Difficulty:** Easy

[LeetCode problem](https://leetcode.com/problems/stone-removal-game/)

## Problem

Alice and Bob alternate removing stones, starting with Alice removing 10. Each subsequent move requires one fewer stone. The first player unable to make a move loses. Determine whether Alice wins for `1 <= n <= 50`.

## Approach: Mathematical thresholds

The cumulative stones required for successive moves are 10, 19, 27, 34, 40, 45, 49, and 52. Each completed move changes whose turn it is. Alice wins when an odd number of moves can be completed.

| Stones | Alice wins |
|---|---|
| 1–9 | false |
| 10–18 | true |
| 19–26 | false |
| 27–33 | true |
| 34–39 | false |
| 40–44 | true |
| 45–48 | false |
| 49–50 | true |

The solution directly checks these thresholds. The eighth move requires 52 stones in total, which exceeds the constraints.

## Examples

- `n = 12` → `true`
- `n = 1` → `false`

## Complexity

- Time: O(1)
- Auxiliary space: O(1)

## Commit message

`feat: add LeetCode 3360 solution`
