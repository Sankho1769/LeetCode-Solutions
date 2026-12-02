# 1202. Smallest String With Swaps

**Difficulty:** Medium

[LeetCode problem](https://leetcode.com/problems/smallest-string-with-swaps/)

## Problem
Given a lowercase string and allowed pairs of indices, return the lexicographically smallest string obtainable by performing any number of allowed swaps.

## Approach: Union Find + Counting Sort
1. Initialize each index as its own component.
2. Unite the endpoints of every allowed swap using union by size and iterative path compression.
3. Group indices by their component representative. Indices are appended in ascending order, so sorting them again is unnecessary.
4. Count the 26 possible letters in each component.
5. Place letters in ascending order at the component's ascending indices.

## Why it works
Swaps along paths in a connected component allow arbitrary permutations of its characters. Different components cannot exchange characters. Assigning the smallest remaining character to the earliest index in each component therefore minimizes the entire string lexicographically.

## Examples
| String | Pairs | Output |
|---|---|---|
| dcab | [[0,3],[1,2]] | bacd |
| dcab | [[0,3],[1,2],[0,2]] | abcd |
| cba | [[0,1],[1,2]] | abc |
| cba | [] | cba |

## Complexity
Let n be the string length and m be the number of pairs.
- Expected amortized time: O((n + m) alpha(n)), assuming constant-time HashMap operations and a fixed 26-letter alphabet.
- Auxiliary space: O(n).

## Implementation changes
The original approach is retained. Recursive find is replaced with iterative path compression, union by size is added, and redundant index sorting is removed.

## Commit message
`feat: add LeetCode 1202 solution`
