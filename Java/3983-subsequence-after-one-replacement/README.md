# 3983. Subsequence After One Replacement

**Difficulty:** Medium  
**Topics:** String, Two Pointers, Greedy

## Problem
Determine whether `s` can become a subsequence of `t` after replacing at most one character of `s` with any lowercase English letter. A subsequence preserves order but need not be contiguous.

## Constraints
- Both strings have lengths between 1 and 100,000.
- Both contain only lowercase English letters.

## Examples
| s | t | Output |
|---|---|---|
| cat | chat | true |
| plane | apple | false |
| abc | axc | true |
| abc | axd | false |

## Approach: Prefix and suffix matching
1. Reject if `s` is longer than `t`.
2. `left[i]` stores the earliest ending position of the first `i` characters of `s` in `t`, or `m` if impossible. `left[0] = -1`.
3. `right[i]` stores the latest starting position of the suffix beginning at `i`, or `-1` if impossible. `right[n] = m`.
4. If the entire prefix matches, return true.
5. For each replacement index `i`, check whether `left[i] + 1 < right[i + 1]`. This ensures at least one unused position between the prefix and suffix for the replacement.

## Dry run
For `s = "abc"`, `t = "axc"`:

```text
s: a b c
t: a x c
   0 1 2
left[1] = 0
right[2] = 2
0 < 2 - 1 => true
```
Replace `b` with `x`.

## Correctness
Greedy forward matching minimizes the ending index of every prefix; greedy backward matching maximizes the starting index of every suffix. Thus, if any valid arrangement with replacement at index i exists, these greedy boundaries also leave at least one position between them. Conversely, whenever a position exists between the boundaries, replacing s[i] with the character at that position yields a valid subsequence. The separate full-prefix check covers zero replacements. Therefore the algorithm returns true exactly when a valid subsequence is possible.

## Complexity
- Time: O(n + m), since each scan advances monotonically.
- Auxiliary space: O(n), for the two arrays.

## Java implementation
See `Solution.java`. The supplied implementation is unchanged.
