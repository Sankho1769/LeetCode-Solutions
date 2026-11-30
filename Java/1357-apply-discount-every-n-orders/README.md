# 1357. Apply Discount Every n Orders

**Difficulty:** Medium

[LeetCode problem](https://leetcode.com/problems/apply-discount-every-n-orders/)

## Problem

Implement a Cashier that calculates customer bills from product IDs, prices and quantities, applying a percentage discount to every nth customer.

## Approach: HashMap and Customer Counter

1. Build a map from product ID to price in the constructor.
2. Increment the customer counter for each call to `getBill`.
3. Sum the price multiplied by quantity for each purchased product.
4. If the counter is divisible by n, multiply the subtotal by `(100 - discount) / 100.0`.
5. Return the resulting bill.

The map provides expected constant-time price lookups. The counter ensures that exactly every nth order receives the discount, and floating-point division preserves fractional amounts.

## Example

For n = 3, discount = 50, products = [1,2,3,4,5,6,7], prices = [100,200,300,400,300,200,100]:

| Customer | Products | Amounts | Final bill |
|---|---|---|---:|
| 1 | [1,2] | [1,2] | 500.0 |
| 2 | [3,7] | [10,10] | 4000.0 |
| 3 | [1,2,3,4,5,6,7] | [1,1,1,1,1,1,1] | 800.0 |
| 4 | [4] | [10] | 4000.0 |
| 5 | [7,3] | [10,10] | 4000.0 |
| 6 | [7,5,3,1,6,4,2] | [10,10,10,9,9,9,7] | 7350.0 |
| 7 | [2,3,5] | [5,3,2] | 2500.0 |

## Complexity

- Constructor: O(p) expected time.
- getBill: O(k) expected time and O(1) additional space.
- Stored map: O(p) space.

Here p is the number of available products and k is the number of distinct products in an order.

## Commit message

`feat: add LeetCode 1357 solution`
