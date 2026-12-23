# 2262. Total Appeal of A String

**Difficulty:** Hard  
**Topics:** String, Dynamic Programming, Counting  
[LeetCode problem](https://leetcode.com/problems/total-appeal-of-a-string/)

## Problem

Return the sum of the number of distinct characters in every non-empty contiguous substring of `s`.

## Constraints

- `1 <= s.length <= 100000`
- `s` contains only lowercase English letters.

## Examples

| Input | Output |
|---|---:|
| `"abbca"` | 28 |
| `"code"` | 20 |

## Approach: Last Occurrence Tracking

`last[c]` stores the previous position of character `c` plus one, or zero if unseen. `cur` stores the sum of appeals of substrings ending at the current index. Extending the previous substrings and adding the singleton increases this sum by `i + 1 - last[c]`. Accumulate `cur` into `ans`, then update `last[c]`.

## Dry Run

For `s = "abbca"`:

| Index | Character | Previous last | Increase | cur | ans |
|---:|---|---:|---:|---:|---:|
| 0 | a | 0 | 1 | 1 | 1 |
| 1 | b | 0 | 2 | 3 | 4 |
| 2 | b | 2 | 1 | 4 | 8 |
| 3 | c | 0 | 4 | 8 | 16 |
| 4 | a | 1 | 4 | 12 | 28 |

## Correctness

Let p be the previous zero-based occurrence of the current character, or -1 if unseen. When extending substrings to index i, this character increases appeal exactly for starting positions p+1 through i, including the new singleton. There are i-p such positions. All other character contributions remain unchanged. Thus the update maintains the correct total appeal for substrings ending at i. Every non-empty substring has exactly one ending index, so summing these totals counts every substring exactly once.

## Complexity

- Time: O(n), one traversal.
- Auxiliary space: O(1), a fixed array of 26 integers.
- A long is needed because the total can exceed the 32-bit integer range.
