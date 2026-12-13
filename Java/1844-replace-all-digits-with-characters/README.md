# 1844. Replace All Digits with Characters

**Difficulty:** Easy  
**Topics:** String, Simulation, Character Arithmetic  
**Problem:** https://leetcode.com/problems/replace-all-digits-with-characters/

## Problem statement
Given a string with lowercase letters at even indices and digits at odd indices, replace each digit with the preceding letter shifted forward by that digit. Every shift is guaranteed not to exceed `z`.

## Examples
| Input | Output |
|---|---|
| `a1c1e1` | `abcdef` |
| `a1b2c3d4e` | `abbdcfdhe` |
| `x0` | `xx` |

## Constraints
- 1 <= s.length <= 100
- Even indices contain lowercase letters; odd indices contain digits.
- Shifted characters never exceed `z`.

## Approach: Character array
Convert the string to a mutable character array. Visit odd indices only. Subtract `'0'` from each digit to obtain its numeric value, then add it to the preceding letter. Cast the result to `char` and return the new string.

## Dry run
For `a1c1e1`:

| Index | Previous letter | Digit | Result |
|---|---|---|---|
| 1 | a | 1 | b |
| 3 | c | 1 | d |
| 5 | e | 1 | f |

Final string: `abcdef`.

## Correctness
Every odd index is visited exactly once. Its preceding even index remains unchanged, and subtracting `'0'` converts the digit to the required shift. Therefore every odd index receives exactly the specified character, while every even index retains its original letter. The returned string satisfies all requirements.

## Complexity
- Time: O(n), including array conversion and string construction.
- Auxiliary space: O(n) for the character array.

## Implementation
See `Solution.java`. The supplied implementation is preserved unchanged.
