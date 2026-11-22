# 2124. Check if All A's Appears Before All B's

**Difficulty:** Easy  
**Problem:** [LeetCode 2124 - Check if All A's Appears Before All B's](https://leetcode.com/problems/check-if-all-as-appears-before-all-bs/)

## Problem Description

Given a string `s` containing only `'a'` and `'b'`, determine whether every `'a'` appears before every `'b'`.

Return `true` if the condition is satisfied; otherwise, return `false`.

## Approach: One-Pass Traversal

We traverse the string from left to right and use a boolean variable, `seenB`, to remember whether a `'b'` has appeared.

- When we encounter `'b'`, set `seenB` to `true`.
- When we encounter `'a'` after `seenB` is already `true`, the order is invalid, so return `false` immediately.
- If the traversal finishes without finding an `'a'` after a `'b'`, return `true`.

This also correctly handles strings containing only `'a'` or only `'b'`.

## Java Solution

```java
class Solution {
    public boolean checkString(String s) {
        boolean seenB = false;

        for (char c : s.toCharArray()) {
            if (c == 'b') {
                seenB = true;
            } else if (seenB) {
                return false;
            }
        }

        return true;
    }
}
```

## Examples

**Example 1**

```text
Input:  s = "aaabbb"
Output: true
```

All `'a'` characters appear before the `'b'` characters.

**Example 2**

```text
Input:  s = "abab"
Output: false
```

An `'a'` appears after a `'b'`, so the order is invalid.

**Example 3**

```text
Input:  s = "bbb"
Output: true
```

There are no `'a'` characters, so the condition is satisfied.

## Complexity Analysis

- **Time Complexity:** `O(n)`, where `n` is the length of the string. Each character is checked at most once.
- **Auxiliary Space Complexity:** `O(1)`, since only one boolean variable is maintained.

## Key Concepts

- String Traversal
- Boolean Flag
- Early Exit
