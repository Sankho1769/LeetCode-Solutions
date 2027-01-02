# 1796. Second Largest Digit in a String

[LeetCode Problem](https://leetcode.com/problems/second-largest-digit-in-a-string/) · **Easy** · **Java**

## Problem Overview

Given an alphanumeric string `s`, return the second-largest numerical digit present in the string. If fewer than two distinct digits occur, return `-1`.

Repeated occurrences of a digit count only once when determining the second-largest digit.

## Approach: Descending Digit Search

The solution checks the digits in descending order, from `9` to `0`. For each digit, `indexOf` determines whether it appears anywhere in the input string.

A boolean flag records whether the largest distinct digit has already been found:

1. When the first present digit is found, mark it as the largest and continue.
2. When the next present digit is found, return it as the second-largest.
3. If the scan finishes without finding a second distinct digit, return `-1`.

Because digits are inspected from largest to smallest, the first two present digits are automatically the largest and second-largest distinct values.

## Java Solution

```java
class Solution {
    public int secondHighest(String s) {
        boolean seen = false;

        for (char digit : "9876543210".toCharArray()) {
            if (s.indexOf(digit) >= 0) {
                if (seen) {
                    return digit - '0';
                }
                seen = true;
            }
        }

        return -1;
    }
}
```

## Complexity Analysis

Let `n` be the length of the input string.

- **Time Complexity:** `O(n)` — at most 10 digits are checked, and each `indexOf` call takes `O(n)` time. Since 10 is constant, the total is `O(10n) = O(n)`.
- **Space Complexity:** `O(1)` — the algorithm uses a fixed-size digit sequence and a constant number of variables.

## Correctness

The algorithm examines every possible digit in strictly descending order. It skips digits that do not occur in the string. The first digit found is therefore the largest digit present, and the second digit found is the largest digit strictly smaller than it. Since each digit value is examined only once, duplicate occurrences cannot affect the result. If fewer than two digit values are present, the algorithm returns `-1`, as required.

## Example

**Input:** `s = "dfa12321afd"`

The distinct digits present are `1`, `2`, and `3`. The descending scan encounters `3` first and `2` second.

**Output:** `2`
