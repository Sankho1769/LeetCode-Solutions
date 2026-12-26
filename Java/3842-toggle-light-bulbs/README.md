# 3842. Toggle Light Bulbs

**Difficulty:** Easy  
**Topics:** Array, Simulation, Boolean Array

## Problem

Initially, all 100 bulbs are off. For each number in `bulbs`, toggle the corresponding bulb. Return the numbers of bulbs that remain on, in ascending order.

## Examples

| bulbs | Output |
|---|---|
| `[10,30,20,10]` | `[20,30]` |
| `[100,100]` | `[]` |

## Constraints

- `1 <= bulbs.length <= 100`
- `1 <= bulbs[i] <= 100`

## Approach

Use a boolean array of size 101, initially false. For each bulb number `b`, invert `on[b]`. Scan indices 1 through 100 and collect those whose values are true.

## Dry Run

| Toggle | Bulbs on |
|---|---|
| 10 | [10] |
| 30 | [10,30] |
| 20 | [10,20,30] |
| 10 | [20,30] |

## Correctness

Initially each array entry correctly represents an off bulb. Each toggle inverts exactly the corresponding entry, preserving the invariant that every entry represents its bulb's current status. After all toggles, scanning the entries in ascending order includes exactly the bulbs that are on and produces the required sorted result.

## Complexity

- Time: O(n + 100) = O(n), where n is the input length.
- Auxiliary space: O(1), since the boolean array has fixed size 101.
- Output space: O(k), where k is the number of bulbs on (at most 100).
