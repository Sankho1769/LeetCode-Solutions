# 2060. Check if an Original String Exists Given Two Encoded Strings

**Difficulty:** Hard  
**Language:** Java  
**Topics:** String, DFS, Dynamic Programming, Memoization

## Problem
Determine whether two encoded strings can represent the same original lowercase string. Each numeric token represents an arbitrary substring of that length. Consecutive digits can represent multiple tokens.

## Constraints
- Both encoded lengths are between 1 and 40.
- Characters are lowercase letters or digits 1–9.
- At most three consecutive digits occur.

## Examples
| s1 | s2 | Output |
|---|---|---|
| internationalization | i18n | true |
| l123e | 44 | true |
| a5b | c5b | false |

## Approach
Use DFS with state `(i, j, d)`, where `d` is the difference between the decoded lengths of the consumed prefixes. Positive `d` means the first string has unmatched wildcard characters; negative means the second does.

1. Parse every nonempty numeric prefix at the current digit position. Add its value for s1 or subtract it for s2.
2. When both next characters are letters or exhausted, consume a letter on the lagging side if the difference is nonzero.
3. When the difference is zero, consume matching literal letters together.
4. Cache visited states. Every transition advances at least one index, so the search is acyclic; a successful state terminates the search immediately.
5. Accept only when both strings end with zero difference.

## Dry run
For `l123e` and `44`, choose numeric tokens `1`, `2`, `3` in the first string and `4`, `4` in the second.
The second string initially supplies four wildcards; matching `l` leaves difference -3. The three numeric tokens add six, producing difference 3. The second token 4 reduces it to -1. Matching `e` restores zero, so both strings can represent `leetcode`.

## Correctness
Every legal digit partition is explored by trying all numeric prefixes. Unmatched positions are wildcards, so a literal on the lagging side can always fill one. When neither side has unmatched positions, two literal letters must agree. These transitions preserve compatibility of consumed prefixes and cover every possible valid alignment. At the terminal state, equal decoded lengths and compatible positions imply a common original string. Conversely, any common original string supplies a digit partition and compatible alignment that the search can follow.

A digit run contributes at most 999 in total. After processing a run, a new run on that same side requires consuming a literal while that side is not ahead. Consequently the difference remains within -999 to 999, covered by the offset array.

## Complexity
- Time: O(m × n × D), with at most three numeric branches per state.
- Space: O(m × n × D) for memoization, plus O(m + n) recursion depth.
- D = 2000 allocated difference states.
