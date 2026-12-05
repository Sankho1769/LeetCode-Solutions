# 3561. Resulting String After Adjacent Removals

**Difficulty:** Medium

[LeetCode problem](https://leetcode.com/problems/resulting-string-after-adjacent-removals/)

## Problem statement
Repeatedly remove the leftmost adjacent pair of alphabetically consecutive characters in either order. The alphabet is circular, so `a` and `z` are consecutive. Return the remaining string.

## Constraints
- 1 <= s.length <= 100000
- Only lowercase English letters.

## Approach: StringBuilder as a stack
Scan characters from left to right. If the current character and the last retained character differ by 1 or 25, pop the last character and discard the current one. Otherwise append the current character.

The processed prefix is always fully reduced. When a new character arrives, the only possible new removable pair is at the end of that prefix. Removing it leaves an already reduced prefix, so this reproduces the leftmost removal rule.

## Dry run

```text
Input: adcb
Read a -> a
Read d -> ad
Read c -> a  (remove dc)
Read b -> empty (remove ab)
```

## Examples
| Input | Output |
|---|---|
| `abc` | `c` |
| `adcb` | empty string |
| `zadb` | `db` |
| `a` | `a` |
| `za` | empty string |
| `aaaa` | `aaaa` |

## Complexity
- Time: O(n), each character is appended or removed at most once.
- Auxiliary space: O(n), for the StringBuilder.

## Commit message
`feat: add LeetCode 3561 solution`
