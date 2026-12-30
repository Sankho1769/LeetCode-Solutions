# 2053. Kth Distinct String in an Array

- **Difficulty:** Easy
- **Topics:** Array, Hash Table, Counting
- **Language:** Java

## Approach: Frequency Counting + Original-Order Traversal

1. Use a `HashMap` to count how many times each string appears.
2. Traverse the original array again so the required order is preserved.
3. For every string whose frequency is exactly `1`, decrement `k`.
4. When `k` becomes `0`, return that string.
5. If fewer than `k` distinct strings exist, return `""`.

## Java Solution

See [`Solution.java`](./Solution.java).

## Complexity Analysis

Let `n` be the number of strings in `arr`.

- **Time Complexity:** `O(n)` — two linear traversals of the array; HashMap operations take `O(1)` on average.
- **Space Complexity:** `O(n)` — the HashMap stores at most `n` distinct strings.

## Key Learning

When a problem requires frequency information but also requires preserving the original array order, count with a HashMap first and then traverse the original array.

## Commit Message

```text
feat(2053): add kth distinct string solution in Java
```
