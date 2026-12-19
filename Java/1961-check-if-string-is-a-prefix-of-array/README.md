# 1961. Check If String Is a Prefix of Array

**Difficulty:** Easy  
**Topics:** Array, String, Two Pointers

[LeetCode problem](https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/)

## Problem
Determine whether `s` equals the concatenation of the first k words for some positive k. A partial final word is not allowed.

## Examples
| s | words | Output |
|---|---|---|
| `iloveleetcode` | `["i","love","leetcode","apples"]` | true |
| `iloveleetcode` | `["apples","i","love","leetcode"]` | false |
| `ab` | `["abc"]` | false |

## Constraints
- 1 <= words.length <= 100
- 1 <= words[i].length <= 20
- 1 <= s.length <= 1000
- All strings contain lowercase English letters.

## Approach: Two Pointers
Track the next character of s with i and the current word with j. Compare every character of each word in order. Reject a mismatch or an attempt to read beyond s. After completing a word, advance j. Return whether i equals the length of s.

## Dry run
For s = `iloveleetcode`:

| Word matched | i |
|---|---:|
| i | 1 |
| love | 5 |
| leetcode | 13 |

The string is fully matched at a word boundary, so return true.

## Correctness
After each completed word, the first i characters of s equal the concatenation of the first j words. Every successful character comparison preserves this matching property. A mismatch prevents any longer prefix from matching, and exhausting s inside a word cannot form a valid prefix. If the loop finishes with i equal to s.length(), at least one complete word has matched because s is nonempty. Otherwise all words were exhausted before matching s. Therefore the algorithm returns true exactly for valid prefix strings.

## Complexity
- Time: O(n), where n is the length of s. At most n successful character comparisons and one failing check occur.
- Auxiliary space: O(1).
