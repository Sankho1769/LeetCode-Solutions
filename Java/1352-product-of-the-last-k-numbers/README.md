# 1352. Product of the Last K Numbers

**Difficulty:** Medium  
**Topics:** Design, Array, Prefix Sum  
**Problem:** https://leetcode.com/problems/product-of-the-last-k-numbers/

## Approach: Prefix Products

Maintain a list of prefix products since the most recent zero, starting with a sentinel `1`.

- `add(num)`: If `num` is zero, reset the prefix list to `[1]`. Otherwise append the previous prefix product multiplied by `num`.
- `getProduct(k)`: If `k >= prefix.size()`, the requested suffix contains a zero, so return `0`. Otherwise divide the latest prefix product by the prefix product just before the last `k` values.

The problem guarantees products fit in a 32-bit signed integer.

## Example

```text
add(3), add(0), add(2), add(5), add(4)
getProduct(2) -> 20
getProduct(3) -> 40
getProduct(4) -> 0
add(8)
getProduct(2) -> 32
```

## Complexity

- **add:** O(1) amortized time
- **getProduct:** O(1) time
- **Space:** O(n), where n is the number of values added since the last zero (worst case O(total adds))

## Java Solution

See [`Solution.java`](Solution.java). The class name is `ProductOfNumbers`, as required by LeetCode.

## Git Commit Message

```text
feat: add LeetCode 1352 product of last k numbers solution
```
