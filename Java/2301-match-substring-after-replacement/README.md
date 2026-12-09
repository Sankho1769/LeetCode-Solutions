# 2301. Match Substring After Replacement

**Difficulty:** Hard | **Language:** Java

[LeetCode problem](https://leetcode.com/problems/match-substring-after-replacement/)

## Problem
Determine whether `sub` can become a contiguous substring of `s` using the given directional character mappings. Each position may be replaced at most once, or left unchanged.

## Constraints
- 1 <= sub.length <= s.length <= 5000
- 0 <= mappings.length <= 1000
- Characters are English letters (case-sensitive) or digits.
- Each mapping contains two distinct characters.

## Examples
| s | sub | mappings | Result |
|---|---|---|---|
| fool3e7bar | leet | e→3, t→7, t→8 | true |
| fooleetbar | f00l | o→0 | false |
| Fool33tbaR | leetd | e→3, t→7, t→8, d→b, p→b | true |

## Approach: Boolean mapping matrix and window enumeration
1. Allocate a 128 × 128 matrix of allowed source-to-target matches.
2. Mark identical characters and explicitly permitted replacements as true.
3. Enumerate every possible starting index in `s`.
4. Compare each aligned character using the matrix. Return true if a complete window matches.
5. Return false if no window matches.

## Dry run
For `s = fool3e7bar`, `sub = leet`, the window starting at index 3 is `l3e7`.

| Pattern | Window | Reason |
|---|---|---|
| l | l | unchanged |
| e | 3 | allowed replacement |
| e | e | unchanged |
| t | 7 | allowed replacement |

All four positions match, so return true.

## Correctness
The matrix contains exactly the permitted single-character transformations, including unchanged characters. A window can be produced from `sub` if and only if every aligned character pair is allowed, because positions can be transformed independently. The algorithm checks every possible window and returns true exactly when one satisfies this condition. It never computes transitive mappings, so chained replacements are not allowed.

## Complexity
Let n = s.length(), m = sub.length(), k = mappings.length, and A = 128.
- Time: O(A² + k + (n-m+1)m), or O(k + (n-m+1)m) for fixed A.
- Auxiliary space: O(A²), or O(1) for fixed A.

The supplied Java implementation is preserved unchanged. It is designed for LeetCode's method-based judge, not a standalone main program.
